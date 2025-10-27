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

 Date: 16/09/2025 12:58:09
*/


-- ----------------------------
-- Table structure for raw
-- ----------------------------
DROP TABLE IF EXISTS "public"."raw";
CREATE TABLE "public"."raw" (
  "id" int8 NOT NULL GENERATED ALWAYS AS IDENTITY (
INCREMENT 1
MINVALUE  1
MAXVALUE 2147483649
START 1
CACHE 1
),
  "raw_id" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
  "name" varchar(255) COLLATE "pg_catalog"."default",
  "qty" int8,
  "version" int8
)
;

-- ----------------------------
-- Records of raw
-- ----------------------------
INSERT INTO "public"."raw" OVERRIDING SYSTEM VALUE VALUES (4, 'BOR-01', 'Bor Tangan', 8, 1);
INSERT INTO "public"."raw" OVERRIDING SYSTEM VALUE VALUES (1, 'KAYU-01', 'Kayu', 490, 1);
INSERT INTO "public"."raw" OVERRIDING SYSTEM VALUE VALUES (3, 'LEM-01', 'Lem Kayu', 196, 1);
INSERT INTO "public"."raw" OVERRIDING SYSTEM VALUE VALUES (2, 'PAKU-01', 'Paku', 960, 1);

-- ----------------------------
-- Auto increment value for raw
-- ----------------------------
SELECT setval('"public"."raw_id_seq"', 4, true);

-- ----------------------------
-- Uniques structure for table raw
-- ----------------------------
ALTER TABLE "public"."raw" ADD CONSTRAINT "raw_raw_id_key" UNIQUE ("raw_id");

-- ----------------------------
-- Primary Key structure for table raw
-- ----------------------------
ALTER TABLE "public"."raw" ADD CONSTRAINT "raw_pkey" PRIMARY KEY ("id");
