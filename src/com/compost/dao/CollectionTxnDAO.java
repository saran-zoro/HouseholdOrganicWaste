package com.compost.dao;
import com.compost.bean.CollectionTxn;
import com.compost.util.DBUtil;
import java.sql.*;
public class CollectionTxnDAO{
    public int generateTxnID() throws Exception{
        Connection con=DBUtil.getDBConnection();
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("SELECT IFNULL(MAX(TXN_ID),0)+1 FROM COLLECTION_TXN_TBL");
        int id = 0;
        if(rs.next())id=rs.getInt(1);
        con.close();
        return id;
    }
    public boolean insertCollectionTxn(CollectionTxn t) throws Exception {
        Connection con=DBUtil.getDBConnection();
        PreparedStatement ps=con.prepareStatement(
                "INSERT INTO COLLECTION_TXN_TBL VALUES(?,?,?,?,?,?,?,?,?,?)"
        );
        ps.setInt(1,t.getTxnID());
        ps.setString(2,t.getSubscriberID());
        ps.setDate(3,t.getCollectionDate());
        ps.setString(4,t.getCollectionWindow());
        ps.setDouble(5,t.getCollectedKg());
        ps.setDouble(6,t.getComputedFeeAmount());
        ps.setString(7,t.getPaymentFlag());
        ps.setString(8,t.getCollectionStatus());
        ps.setString(9,t.getCollectorStaffID());
        ps.setString(10,t.getRemarks());
        int n =ps.executeUpdate();
        con.close();
        return n==1;
    }
}
