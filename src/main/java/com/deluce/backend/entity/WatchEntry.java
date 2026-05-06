package com.deluce.backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("watch_entry")
public class WatchEntry {

    @TableId(type = IdType.INPUT)
    private String id;

    private String title;

    private String status;

    @TableField("current_ep")
    private Integer currentEp;

    @TableField("total_ep")
    private Integer totalEp;

    private String url;

    @TableField("updated_at")
    private Long updatedAt;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getCurrentEp() {
        return currentEp;
    }

    public void setCurrentEp(Integer currentEp) {
        this.currentEp = currentEp;
    }

    public Integer getTotalEp() {
        return totalEp;
    }

    public void setTotalEp(Integer totalEp) {
        this.totalEp = totalEp;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
    }
}
