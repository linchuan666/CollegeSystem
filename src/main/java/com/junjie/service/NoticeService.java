package com.junjie.service;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.Notice;
import com.junjie.domain.po.SysUser;

/**
 * 通知公告业务服务接口
 * <p>
 * 继承自MyBatis-Plus的IService<Notice>，自动拥有通知公告表的通用CRUD方法。
 * 后续可扩展通知相关的业务方法，如：按发布时间倒序查询最新通知、
 * 置顶通知管理、按用户角色推送通知等。
 * </p>
 */
public interface NoticeService extends IService<Notice> {

}
