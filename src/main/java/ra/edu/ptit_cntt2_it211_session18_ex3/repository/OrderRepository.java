package ra.edu.ptit_cntt2_it211_session18_ex3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it211_session18_ex3.model.entity.Order;
import ra.edu.ptit_cntt2_it211_session18_ex3.model.entity.User;


import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserOrderByCreatedDateDesc(User user);
}
