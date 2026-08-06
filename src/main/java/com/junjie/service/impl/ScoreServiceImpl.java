package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Score;
import com.junjie.mapper.ScoreMapper;
import com.junjie.service.ScoreService;
import org.springframework.stereotype.Service;

@Service
public class ScoreServiceImpl
        extends ServiceImpl<ScoreMapper, Score>
        implements ScoreService
{
}
