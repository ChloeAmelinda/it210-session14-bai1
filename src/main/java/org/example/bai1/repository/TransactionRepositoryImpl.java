package org.example.bai1.repository;


import lombok.RequiredArgsConstructor;
import org.example.bai1.model.Order;
import org.example.bai1.model.Wallet;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;


@Repository
@RequiredArgsConstructor
public class TransactionRepositoryImpl implements ITransactionRepository {

    private final SessionFactory sessionFactory;

    @Override
    public void processPayment(Long orderId, Long walletId, double amount) {

        Session session = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Order order = session.get(Order.class, orderId);
            order.setStatus("PAID");
            session.update(order);
            if (true) throw new RuntimeException("Lỗi kết nối ví!");

            // 3. Lấy wallet
            Wallet wallet = session.get(Wallet.class, walletId);
            wallet.setBalance(wallet.getBalance() - amount);
            session.update(wallet);

            // 4. Commit
            tx.commit();

        } catch (Exception e) {

            // 5. Rollback
            if (tx != null) {
                tx.rollback();
            }

            System.out.println("Lỗi: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}
