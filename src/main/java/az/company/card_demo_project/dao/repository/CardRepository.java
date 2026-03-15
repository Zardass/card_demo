package az.company.card_demo_project.dao.repository;

import az.company.card_demo_project.dao.entity.CardEntity;
import az.company.card_demo_project.mapper.CardMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CardRepository {
    private final JdbcTemplate jdbcTemplate;

    public void save(CardEntity cardEntity) {
        var sql = "INSERT INTO cards(holder_name,pan,cvv,expired_date,balance,status) VALUES(?,?,?,?,?,?)";
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cardEntity.getHolderName());
            ps.setString(2, cardEntity.getPan());
            ps.setString(3, cardEntity.getCvv());
            ps.setObject(4,cardEntity.getExpiryDate());
            ps.setObject(5,cardEntity.getBalance());
            ps.setString(6,cardEntity.getStatus());
            return ps;
        });
    }

    public void updateStatus(String pan, String status) {
        var sql = "UPDATE cards SET status = ? WHERE pan = ?";
        jdbcTemplate.update(sql, status, pan);
    }

    public void increaseBalance(String pan, BigDecimal amount) {
        var sql = "UPDATE cards SET balance = balance + ? WHERE pan = ?";
        jdbcTemplate.update(sql,amount,pan);
    }

    public void updateExpiredDate(String pan, LocalDate expiredDate) {
        var sql =  "UPDATE cards SET expired_date = ? WHERE pan = ?";
        jdbcTemplate.update(sql,expiredDate,pan);
    }

    public List<CardEntity> findAllCards(){
        var sql  = "SELECT * FROM cards";
        return jdbcTemplate.query(sql, CardMapper.Mapper);
    }

    public Optional<CardEntity> findCardById(Long id){
        var sql = "SELECT * FROM cards WHERE id = ?";
        try{
           return Optional.ofNullable(jdbcTemplate.queryForObject(sql,CardMapper.Mapper,id));
        }
        catch (EmptyResultDataAccessException exc){
            return Optional.empty();
        }
    }

    public void deleteCardById(Long id){
        var sql = "DELETE FROM cards WHERE id = ?";
        jdbcTemplate.update(sql,id);
    }
}
