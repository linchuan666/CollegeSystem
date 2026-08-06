package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Notice;
import com.junjie.mapper.NoticeMapper;
import com.junjie.service.NoticeService;
import org.springframework.stereotype.Service;

@Service
public class NoticeServiceImpl
    extends ServiceImpl<NoticeMapper, Notice>
        implements NoticeService {

}
