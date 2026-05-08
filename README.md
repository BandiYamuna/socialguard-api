# SocialGuard API

## Project Overview

SocialGuard API is a Spring Boot backend microservice that implements:
- REST APIs
- Redis-based virality engine
- Atomic concurrency guardrails
- Notification batching
- Scheduled notification processing

This project was developed as part of a Backend Engineering Assignment.

---

## Tech Stack

- Java 17
- Spring Boot 3.x
- PostgreSQL
- Redis
- Spring Data JPA
- Spring Data Redis

---

## Features

### Core APIs
- Create Post
- Add Comment
- Like Post

### Redis Virality Engine
- Human Like = +20 points
- Human Comment = +50 points

### Atomic Guardrails
- Horizontal Cap:
  Maximum 100 bot replies per post

- Vertical Cap:
  Maximum comment depth = 20

- Cooldown Cap:
  Same bot cannot interact with same user within 10 minutes

### Notification Engine
- Notification throttling using Redis TTL
- Redis List batching
- Scheduled summary notifications every 5 minutes

---

## API Endpoints

### Create Post
POST /api/posts

### Add Comment
POST /api/posts/{postId}/comments

### Like Post
POST /api/posts/{postId}/like

---

## How To Run

1. Start PostgreSQL
2. Start Redis
3. Run Spring Boot application

Application runs on:
http://localhost:8080

---

## Redis Keys Used

- post:{id}:virality_score
- post:{id}:bot_count
- cooldown:bot_{id}:human_{id}
- notif:cooldown:user:{id}
- user:{id}:pending_notifs

---

## Concurrency Protection

Redis atomic increment operations are used to ensure thread-safe concurrency handling for:
- bot reply limits
- virality score updates
- cooldown management

---

## Scheduler

A Spring @Scheduled task runs every 5 minutes to:
- process pending notifications
- summarize interactions
- clear Redis notification lists