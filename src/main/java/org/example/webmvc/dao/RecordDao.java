package org.example.webmvc.dao;

import org.example.webmvc.entity.Record;
import org.example.webmvc.entity.RecordStatus;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class RecordDao {
    @PersistenceContext
    private EntityManager entityManager;


    public List<Record> findAllRecords() {
        List<Record> records = entityManager.createQuery("from Record order by id asc", Record.class).getResultList();
        return records;
    }


    public void saveRecord(Record record) {
        entityManager.persist(record);
    }


    public void updateRecord(int id, RecordStatus newStatus) {
        var query = entityManager.createQuery("update Record set status = :status where id = :id")
                .setParameter("status", newStatus)
                .setParameter("id", id);
        query.executeUpdate();
    }


    public void deleteRecord(int id) {
        var query = entityManager.createQuery("delete from Record where id = :id")
                .setParameter("id", id);
        query.executeUpdate();
    }
}
