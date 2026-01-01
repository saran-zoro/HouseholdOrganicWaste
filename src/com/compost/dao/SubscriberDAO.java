package com.compost.dao;
import com.compost.bean.Subscriber;
import com.compost.util.DBUtil;
import java.sql.*;
public class SubscriberDAO {
    public Subscriber findSubscriber(String id) throws Exception {
        Subscriber s=null;
        try (Connection con=DBUtil.getDBConnection();
             PreparedStatement ps=con.prepareStatement("SELECT * FROM SUBSCRIBER_TBL WHERE SUBSCRIBER_ID=?")) {
            ps.setString(1,id);
            try (ResultSet rs=ps.executeQuery()) {
                if (rs.next()) {
                    s =new Subscriber();
                    s.setSubscriberID(rs.getString(1));
                    s.setHouseOrFlatNo(rs.getString(2));
                    s.setStreetOrBlockName(rs.getString(3));
                    s.setResidentName(rs.getString(4));
                    s.setContactNumber(rs.getString(5));
                    s.setEmail(rs.getString(6));
                    s.setCollectionPlanType(rs.getString(7));
                    s.setPreferredCollectionWindow(rs.getString(8));
                    s.setPerKgRate(rs.getDouble(9));
                    s.setMaxDailyKg(rs.getDouble(10));
                    s.setSubscriptionStartDate(rs.getDate(11));
                    s.setSubscriptionStatus(rs.getString(12));
                    s.setPendingAmount(rs.getDouble(13));
                }
            }
        }
        return s;
    }
    public boolean insertSubscriber(Subscriber s) throws Exception {
        try (Connection con=DBUtil.getDBConnection();
             PreparedStatement ps=con.prepareStatement("INSERT INTO SUBSCRIBER_TBL VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)")) {
            ps.setString(1,s.getSubscriberID());
            ps.setString(2,s.getHouseOrFlatNo());
            ps.setString(3,s.getStreetOrBlockName());
            ps.setString(4,s.getResidentName());
            ps.setString(5,s.getContactNumber());
            ps.setString(6,s.getEmail());
            ps.setString(7,s.getCollectionPlanType());
            ps.setString(8,s.getPreferredCollectionWindow());
            ps.setDouble(9,s.getPerKgRate());
            ps.setDouble(10,s.getMaxDailyKg());
            ps.setDate(11,s.getSubscriptionStartDate());
            ps.setString(12,s.getSubscriptionStatus());
            ps.setDouble(13,s.getPendingAmount());
            return ps.executeUpdate()==1;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Subscriber exists");
            return false;
        }
    }
    public boolean updatePendingAmount(String id, double amt) throws Exception {
        try (Connection con=DBUtil.getDBConnection();
             PreparedStatement ps=con.prepareStatement("UPDATE SUBSCRIBER_TBL SET PENDING_AMOUNT=? WHERE SUBSCRIBER_ID=?")) {
            ps.setDouble(1,amt);
            ps.setString(2,id);
            return ps.executeUpdate()==1;
        }
    }
}
