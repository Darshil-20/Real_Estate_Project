package dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class TransactionsDTO implements Serializable {
    private Integer id;
    private Integer userId;
    private String userName;
    private BigDecimal amount;
    private Date createdAt;

    public TransactionsDTO() {}

    public TransactionsDTO(Integer id, Integer userId, String userName, BigDecimal amount, Date createdAt) {
        this.id = id;
        this.userId = userId;
        this.userName = userName;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
} 