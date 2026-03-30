package com.vti.entity;
import java.util.Date;
public class Group {

    private int id;
    private String groupName;
    private Account creator;
    private Account[] accounts;
    private Date createDate;

    // a) Constructor không parameter
    public Group() {

    }

    // b) Constructor đầy đủ Account[]
    public Group(String groupName, Account creator, Account[] accounts, Date createDate) {
        this.groupName = groupName;
        this.creator = creator;
        this.accounts = accounts;
        this.createDate = createDate;
    }

    // c) Constructor với usernames
    public Group(String groupName, Account creator, String[] usernames, Date createDate) {
        this.groupName = groupName;
        this.creator = creator;
        this.createDate = createDate;
        this.accounts = new Account[usernames.length];
        for (int i = 0; i < usernames.length; i++) {
            this.accounts[i] = new Account();
            this.accounts[i].setUsername(usernames[i]);
        }
    }
    public void setUsername(String username) {
        // dùng cho Account nên không cần ở đây
    }
}
