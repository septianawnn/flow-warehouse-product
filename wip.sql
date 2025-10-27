/*
 Navicat Premium Data Transfer

 Source Server         : My Database
 Source Server Type    : PostgreSQL
 Source Server Version : 160003 (160003)
 Source Host           : localhost:5432
 Source Catalog        : my_database
 Source Schema         : public

 Target Server Type    : PostgreSQL
 Target Server Version : 160003 (160003)
 File Encoding         : 65001

 Date: 16/09/2025 12:58:15
*/


-- ----------------------------
-- Table structure for wip
-- ----------------------------
DROP TABLE IF EXISTS "public"."wip";
CREATE TABLE "public"."wip" (
  "id" int8 NOT NULL GENERATED ALWAYS AS IDENTITY (
INCREMENT 1
MINVALUE  1
MAXVALUE 2561738624
START 1
CACHE 1
),
  "product_id" varchar(255) COLLATE "pg_catalog"."default",
  "name" varchar(255) COLLATE "pg_catalog"."default",
  "prosess" varchar(255) COLLATE "pg_catalog"."default",
  "qty" int8,
  "version" int8
)
;

-- ----------------------------
-- Records of wip
-- ----------------------------
INSERT INTO "public"."wip" OVERRIDING SYSTEM VALUE VALUES (1, 'MEJA-01', NULL, 'cutting', 1, 1);
INSERT INTO "public"."wip" OVERRIDING SYSTEM VALUE VALUES (3, 'MEJA-01', NULL, 'sawing', 0, 1);
INSERT INTO "public"."wip" OVERRIDING SYSTEM VALUE VALUES (4, 'MEJA-01', NULL, 'finishing', 0, 2);

-- ----------------------------
-- Auto increment value for wip
-- ----------------------------
SELECT setval('"public"."wip_id_seq"', 4, true);

-- ----------------------------
-- Primary Key structure for table wip
-- ----------------------------
ALTER TABLE "public"."wip" ADD CONSTRAINT "wip_pkey" PRIMARY KEY ("id");
