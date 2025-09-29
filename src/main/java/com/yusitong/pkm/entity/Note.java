package com.yusitong.pkm.entity;

import java.time.LocalDateTime;

    // Note类：描述“笔记”的实体类
    public class Note {
        // 1. 字段（笔记的特征）：用private封装，不让外部直接修改
        private Long id;          // 笔记编号（比如1、2、3，唯一标识一个笔记）
        private String title;     // 笔记标题（比如“Java学习笔记”）
        private String content;   // 笔记内容（具体的笔记文字）
        private LocalDateTime createTime;  // 笔记创建时间（创建时自动生成）
        private LocalDateTime updateTime;  // 笔记更新时间（修改时自动更新）


        // 2. 构造方法：创建笔记的方式
        // 无参构造：创建空笔记，自动设置当前时间为创建/更新时间
        public Note() {
            this.createTime = LocalDateTime.now();  // LocalDateTime.now() = 获取当前系统时间
            this.updateTime = LocalDateTime.now();
        }

        // 带参构造：传标题和内容，先调用无参构造（复用时间初始化），再设置标题和内容
        public Note(String title, String content) {
            this();  // “this()”表示调用当前类的无参构造，避免重复写时间初始化代码
            this.title = title;    // 把传入的“标题”赋值给笔记的title字段
            this.content = content;// 把传入的“内容”赋值给笔记的content字段
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
            this.updateTime = LocalDateTime.now();
        }


        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
            this.updateTime = LocalDateTime.now();
        }

        public LocalDateTime getCreateTime() {
            return createTime;
        }

        public void setCreateTime(LocalDateTime createTime) {
            this.createTime = createTime;
        }

        public LocalDateTime getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(LocalDateTime updateTime) {
            this.updateTime = updateTime;
        }

    }



