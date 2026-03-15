package az.company.card_demo_project.dao.repository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TableRepository {
    private final JdbcTemplate jdbcTemplate;

    @PostConstruct
    public void createCardTable(){
        String sql = """
                    CREATE TABLE IF NOT EXISTS cards(
                    id BIGSERIAL PRIMARY KEY,
                    holder_name VARCHAR(64) NOT NULL,
                    pan VARCHAR(64) NOT NULL UNIQUE,
                    cvv VARCHAR(16) NOT NULL,
                    expired_date DATE NOT NULL,
                    balance NUMERIC(15,2) NOT NULL,
                    status VARCHAR(16) NOT NULL
                    );
                    """;
        jdbcTemplate.execute(sql);
    }
}
