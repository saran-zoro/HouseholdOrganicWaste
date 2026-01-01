package com.compost.service;

import com.compost.bean.*;
import com.compost.dao.*;
import com.compost.util.*;
import java.sql.Date;
public class CompostService {
    private SubscriberDAO sdao=new SubscriberDAO();
    private CollectionTxnDAO tdao=new CollectionTxnDAO();
    public boolean registerNewSubscriber(Subscriber s) throws Exception {
        if(s.getSubscriberID()==null||s.getSubscriberID().trim().equals(""))
            throw new ValidationException("SubscriberIDrequired");
        Subscriber existing=sdao.findSubscriber(s.getSubscriberID());
        if(existing!=null)
            throw new ValidationException("Subscriber ID already exists");
        if(s.getPerKgRate()<=0)
            throw new ValidationException("Rate positive");
        if(s.getMaxDailyKg()<=0)
            throw new ValidationException("Max daily be positive");
        s.setSubscriptionStatus("ACTIVE");
        s.setPendingAmount(0.0);
        return sdao.insertSubscriber(s);
    }
    public boolean recordCollection(
            String sid,
            Date cdate,
            String win,
            double kg,
            String status,
            String staff,
            String remarks
    ) throws Exception {
        Subscriber s=sdao.findSubscriber(sid);
        if(s==null)
            throw new ValidationException("Subscriber not found");
        if(!"ACTIVE".equals(s.getSubscriptionStatus()))
            throw new ValidationException("Subscriber is not active");
        double tolerance=1.0;
        if(status.equals("SUCCESS")) {
            if(kg<=0)
                throw new ValidationException("Collected weight must be > 0");
            if(kg>s.getMaxDailyKg()+tolerance)
                throw new CollectionWeightExceededException("Weight exceeds allowed limit");
        }
        double fee=0.0;
        if(status.equals("SUCCESS"))
            fee=kg*s.getPerKgRate();
        int id=tdao.generateTxnID();
        CollectionTxn t=new CollectionTxn();
        t.setTxnID(id);
        t.setSubscriberID(sid);
        t.setCollectionDate(cdate);
        t.setCollectionWindow(win);
        t.setCollectedKg(kg);
        t.setComputedFeeAmount(fee);
        t.setPaymentFlag("NO");
        t.setCollectionStatus(status);
        t.setCollectorStaffID(staff);
        t.setRemarks(remarks);
        boolean ok=tdao.insertCollectionTxn(t);
        if(ok&&fee>0)
            sdao.updatePendingAmount(sid,s.getPendingAmount()+fee);
        return ok;
    }
}

