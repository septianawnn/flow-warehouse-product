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

 Date: 16/09/2025 12:58:02
*/


-- ----------------------------
-- Table structure for finished
-- ----------------------------
DROP TABLE IF EXISTS "public"."finished";
CREATE TABLE "public"."finished" (
  "id" int8 NOT NULL GENERATED ALWAYS AS IDENTITY (
INCREMENT 1
MINVALUE  1
MAXVALUE 2541254315
START 1
CACHE 1
),
  "product_id" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
  "qty" int8,
  "name" varchar(255) COLLATE "pg_catalog"."default",
  "version" int8
)
;

-- ----------------------------
-- Records of finished
-- ----------------------------
INSERT INTO "public"."finished" OVERRIDING SYSTEM VALUE VALUES (2, 'KURSI-01', 0, 'Kursi', 0);
INSERT INTO "public"."finished" OVERRIDING SYSTEM VALUE VALUES (1, 'MEJA-01', 1, 'Meja', 2);

-- ----------------------------
-- Auto increment value for finished
-- ----------------------------
SELECT setval('"public"."finished_id_seq"', 2, true);

-- ----------------------------
-- Uniques structure for table finished
-- ----------------------------
ALTER TABLE "public"."finished" ADD CONSTRAINT "finished_product_id_key" UNIQUE ("product_id");

-- ----------------------------
-- Primary Key structure for table finished
-- ----------------------------
ALTER TABLE "public"."finished" ADD CONSTRAINT "finished_pkey" PRIMARY KEY ("id");
