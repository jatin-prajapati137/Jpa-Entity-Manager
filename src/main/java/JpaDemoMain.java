import jakarta.persistence.EntityManager;

public class JpaDemoMain {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();

        try{
//            UserClassHibernate user = new UserClassHibernate(1L, "jatin");
            UserClassHibernate user = new UserClassHibernate("mishu");
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
            System.out.println("User Saved: " + user.getId());
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            em.close();
        }
    }
}
