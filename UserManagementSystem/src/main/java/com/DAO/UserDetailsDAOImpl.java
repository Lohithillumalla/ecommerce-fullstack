package com.DAO;

import java.util.Iterator;
import java.util.List;
import java.util.logging.ErrorManager;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.entity.AdminDetails;
import com.entity.UserDetails;

public class UserDetailsDAOImpl implements UserDetailsDAO
{

	@Override
	public void insertUserDetails(UserDetails userDetails){
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("UserManagementSystem");
		/* Load The Persistance.xml file */
		EntityManager em=emf.createEntityManager();
		/* Establish the connection*/
		/* Creating the platform*/
		EntityTransaction transaction=em.getTransaction();
		/* Begin the Transaction*/
		transaction.begin();
		/*Insertion */
		/*Commit the Transaction*/
		em.persist(userDetails);
		System.out.println("data inserted");
		transaction.commit();
		
	}

	@Override
	public void updatePasswordOfTheUserMobileNumber() {
		String update="Update UserDetails user set user.userpassword='1111' where user.mobilenumber=7893709312";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("UserManagementSystem");
		EntityManager em=emf.createEntityManager();
		EntityTransaction transaction=em.getTransaction();
		transaction.begin();
		
		Query query=em.createQuery(update);
//		System.out.println(query);
		int result=query.executeUpdate();
		if(result!=0)
		{
			System.out.println("Updated");
		}
		else
		{
			System.out.println("no data found");
		}
		transaction.commit();
		
		
	}

	@Override
	public void deleteRecordOfTheUsername() {
		//jpql-->java persistance query langauge
		String delete="Delete from UserDetails user where user.username='dinga'";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("UserManagementSystem");
		EntityManager em=emf.createEntityManager();
		EntityTransaction transaction=em.getTransaction();
		transaction.begin();
		//sql que66ry
		Query query=em.createQuery(delete);
//		System.out.println(query);
		int result=query.executeUpdate();
		if(result!=0)
		{
			System.out.println("deleted");
		}
		else
		{
			System.out.println("no data found");
		}
		transaction.commit();
		
		
	}

	@Override
	public void updatePasswordOfTheUserByUsingMobileNumber(String password,long mobileNumber) {
		String update="update UserDetails ud set ud.userpassword=?1 where ud.mobilenumber=?2";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("UserManagementSystem");
		EntityManager em=emf.createEntityManager();
		EntityTransaction transaction=em.getTransaction();
		transaction.begin();
		Query query=em.createQuery(update);
		query.setParameter(1, password);
		query.setParameter(2, mobileNumber);
		int result=query.executeUpdate();
		transaction.begin();
		if(result!=0)
		{
			System.out.println("Updated password successfully");
		}
		else
		{
			System.out.println("details not found");
		}
		transaction.commit();
		
	}

	@Override
	public void getUserDetailsByUsingMobileNumAndEmailId(String email, long mobilenum) {
		String select="Select user from UserDetails user where user.useremailid=:mailid and user.mobilenumber=:mobile";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("UserManagementSystem");
		EntityManager em=emf.createEntityManager();
		EntityTransaction transaction=em.getTransaction();
		transaction.begin();
		Query query=em.createQuery(select);
		query.setParameter("mailid",email );
		query.setParameter("mobile", mobilenum);
		try {
			UserDetails userDetails=(UserDetails)query.getSingleResult();
			System.out.println("Login Successfull");
		}
		catch(Exception e)
		{
			System.out.println("Invalid mobilenumber or emailid");
		}
		
	}

	@Override
	public void getAllUserDetails() {
//		String select ="Select ud from UserDetails ud";
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("UserManagementSystem");
		EntityManager em=emf.createEntityManager();
		EntityTransaction transaction=em.getTransaction();
		transaction.begin();
		Query query=em.createNamedQuery("getalluserDetails");
		try {
			List<UserDetails> listofuserdetails=query.getResultList();
			for(UserDetails userDetails : listofuserdetails)
			{
				System.out.println("User Name:"+ userDetails.getUsername());
				System.out.println("User Number"+userDetails.getMobilenumber());
				System.out.println("User EmailID"+userDetails.getUseremailid());
			}
		} catch (Exception e) {
			System.out.println("no data ");
		}
		
		
	}

	@Override
	public void insertAdminDetails(AdminDetails adminDetails) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("UserManagementSystem");
		
		EntityManager em=emf.createEntityManager();
	
		EntityTransaction transaction=em.getTransaction();
		transaction.begin();
		em.persist(adminDetails);
		System.out.println("data inserted");
		transaction.commit();
		
	}

	@Override
	public boolean getAdminDetailsUsingEmailIdAndPassword(String adminEmailId, String adminPassword) {
		String select ="Select ud from AdminDetails ud where ud.emailId= :MailId and ud.password= :AdminPassword";
        EntityManagerFactory emf=Persistence.createEntityManagerFactory("UserManagementSystem");
		EntityManager em=emf.createEntityManager();
		EntityTransaction transaction=em.getTransaction();
		transaction.begin();
		Query query=em.createQuery(select);
		query.setParameter("MailId", adminEmailId);
		query.setParameter("AdminPassword", adminPassword);
		try {
			AdminDetails ad =(AdminDetails) query.getSingleResult();
			 
		    System.out.println(ad.getAdminId());
		    System.out.println(ad.getEmailId());
		    System.out.println(ad.getPassword());
		    System.out.println(ad.getRoleOfAdmin());
			
			return true;
		
			
			
		}
		catch (Exception e) {
			System.out.println("Invalied User details");
			
			return false;
		}
		
	}

	@Override
	public void getAllUserDetailsByUsingMobileNumber1(long mobilenumber) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("UserManagementSystem");
		EntityManager em=emf.createEntityManager();
		EntityTransaction transaction=em.getTransaction();
		transaction.begin();
		Query query=em.createNamedQuery("getalluserDetailsByUsingMobileNumber");
		query.setParameter(1, mobilenumber);
		try {
			UserDetails userdetails=(UserDetails) query.getSingleResult();
			System.out.println(userdetails.getUserid());
			System.out.println(userdetails.getUsername());
			System.out.println(userdetails.getUseremailid());
			System.out.println(userdetails.getMobilenumber());
			System.out.println(userdetails.getUserpassword());
			System.out.println(userdetails.getGender());
			System.out.println(userdetails.getAddress());
			
			
		}
		catch (Exception e) {
			System.out.println("Invalid Mobile Number");
		}
		
	}

	@Override
	public void getUserDetailsByUsingGender(String gender) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("UserManagementSystem");
		EntityManager em=emf.createEntityManager();
		EntityTransaction transaction=em.getTransaction();
		transaction.begin();
		Query query=em.createNamedQuery("getalluserDetailsByUsingGender");
		query.setParameter(1, gender);
		try {
			List<UserDetails> list=query.getResultList();
			for(UserDetails userDetails:list)
			{
				System.out.println(userDetails.getUserid());
				System.out.println(userDetails.getUsername());
				System.out.println(userDetails.getUseremailid());
				System.out.println(userDetails.getMobilenumber());
				System.out.println(userDetails.getUserpassword());
				System.out.println(userDetails.getGender());
				System.out.println(userDetails.getAddress());
			}
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		
	}

}
