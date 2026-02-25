package com.labourhand.controller;

import com.labourhand.dto.RatingDTO;
import com.labourhand.entity.Rating;
import com.labourhand.service.RatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;