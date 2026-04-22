package ra.edu.ptit_cntt2_it210_session13_ex4.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it210_session13_ex4.model.entity.Medicine;

import java.util.Date;
import java.util.List;

@Repository
public class MedicineRepository {
    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findExpiredMedicine() {
        Session session = sessionFactory.getCurrentSession();
        try{
            String hqlSelect = "FROM Medicine m WHERE m.expiryDate < :currentDate";
            Query<Medicine> query = session.createQuery(hqlSelect, Medicine.class);
            query.setParameter("currentDate", new Date());
            return query.getResultList();
        } catch (Exception e) {
            System.out.println("Lỗi");
            return null;
        }finally {
            session.close();
        }
    }
}
