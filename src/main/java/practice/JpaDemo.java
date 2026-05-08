package practice;

import jakarta.persistence.EntityManager;

public class JpaDemo {
    public static void main(String[] args) {
        EntityManager entityManager = JpaUtils.getEntityManager();

        try{
            UserCHibernate user = new UserCHibernate("mishu");
            entityManager.getTransaction().begin();
            entityManager.persist(user);
            entityManager.getTransaction().commit();
            System.out.println("User Saved " + user.getId());
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            entityManager.close();
        }
    }
}
