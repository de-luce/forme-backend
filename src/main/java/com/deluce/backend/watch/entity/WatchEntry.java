package com.deluce.backend.watch.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.Data;

@Data
@Table("watch_entry")
public class WatchEntry {

    @Id(keyType = KeyType.None)
    private String id;
    private String title;
    private String status;
    @Column("current_ep")
    private Integer currentEp;
    @Column("sort_order")
    private Integer sortOrder;
    @Column("updated_at")
    private Long updatedAt;
}
