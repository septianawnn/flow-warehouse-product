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

 Date: 16/09/2025 12:57:53
*/


-- ----------------------------
-- Table structure for bill_of_materials
-- ----------------------------
DROP TABLE IF EXISTS "public"."bill_of_materials";
CREATE TABLE "public"."bill_of_materials" (
  "product_id" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
  "raw_id" varchar(255) COLLATE "pg_catalog"."default" NOT NULL,
  "required_qty" int8
)
;

-- ----------------------------
-- Records of bill_of_materials
-- ----------------------------
INSERT INTO "public"."bill_of_materials" VALUES ('MEJA-01', 'KAYU-01', 5);
INSERT INTO "public"."bill_of_materials" VALUES ('MEJA-01', 'PAKU-01', 20);
INSERT INTO "public"."bill_of_materials" VALUES ('MEJA-01', 'LEM-01', 2);
INSERT INTO "public"."bill_of_materials" VALUES ('MEJA-01', 'BOR-01', 1);
INSERT INTO "public"."bill_of_materials" VALUES ('KURSI-01', 'KAYU-01', 2);
INSERT INTO "public"."bill_of_materials" VALUES ('KURSI-01', 'PAKU-01', 15);
INSERT INTO "public"."bill_of_materials" VALUES ('KURSI-01', 'LEM-01', 2);
INSERT INTO "public"."bill_of_materials" VALUES ('KURSI-01', 'BOR-01', 1);

-- ----------------------------
-- Primary Key structure for table bill_of_materials
-- ----------------------------
ALTER TABLE "public"."bill_of_materials" ADD CONSTRAINT "bill_of_materials_pkey" PRIMARY KEY ("product_id", "raw_id");

-- ----------------------------
-- Foreign Keys structure for table bill_of_materials
-- ----------------------------
ALTER TABLE "public"."bill_of_materials" ADD CONSTRAINT "bill_of_materials_product_id_fkey" FOREIGN KEY ("product_id") REFERENCES "public"."finished" ("product_id") ON DELETE CASCADE ON UPDATE NO ACTION;
ALTER TABLE "public"."bill_of_materials" ADD CONSTRAINT "bill_of_materials_raw_id_fkey" FOREIGN KEY ("raw_id") REFERENCES "public"."raw" ("raw_id") ON DELETE CASCADE ON UPDATE NO ACTION;
