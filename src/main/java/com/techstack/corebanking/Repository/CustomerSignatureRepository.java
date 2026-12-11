package com.techstack.corebanking.Repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.StringReader;
import java.sql.Types;

@Repository
public class CustomerSignatureRepository {

    private final JdbcTemplate jdbcTemplate;

    public CustomerSignatureRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Generate CIF_SIG_ID from Oracle sequence


    // Get next specimen number for customer
    public int getNextSpecimenNo() {

        Integer maxNo = jdbcTemplate.queryForObject(
                """
                SELECT NVL(MAX(SPECIMEN_NO), 0)
                FROM SVTM_CIF_SIG_DET
                """,
                Integer.class
        );

        return maxNo + 1;
    }

    // Get next customer image sequence number
    public int getNextImageSeqNo() {

        Integer maxNo = jdbcTemplate.queryForObject(
                """
                SELECT NVL(MAX(SEQ_NO), 0)
                FROM STTM_CUST_IMAGE
                """,
                Integer.class
        );

        return maxNo + 1;
    }

    // Insert master record
    public void insertMaster(
            String cifId,
            String cifSigId,
            String branch,
            String cifSigName,
            String cifSigTitle) {

        String sql = """
                INSERT INTO SVTM_CIF_SIG_MASTER
                (
                    CIF_ID,
                    CIF_SIG_ID,
                    BRANCH,
                    CIF_SIG_NAME,
                    CIF_SIG_TITLE,
                    RECORD_STAT,
                    AUTH_STAT,
                    MOD_NO,
                    MAKER_ID,
                    CHECKER_ID,
                    MAKER_DT_STAMP,
                    CHECKER_DT_STAMP,
                    REPL_TO_ACC,
                    ONCE_AUTH
                )
                VALUES (?, ?, ?, ?, ?, 'O','A',1,'TAKEON02','TAKWON02',TRUNC(SYSDATE),TRUNC(SYSDATE),'Y','Y')
                """;

        jdbcTemplate.update(
                sql,
                cifId,
                cifSigId,
                branch,
                cifSigName,
                cifSigTitle
        );
    }

    // Insert signature detail
    public void insertSignatureDetail(
            String cifId,
            String cifSigId,
            int specimenNo,
            int specimenSeqNo,
          //  String signature,
            String sigText,
           // byte[] signImg,
            String fileType) {

        String sql = """
                INSERT INTO SVTM_CIF_SIG_DET
                (
                    CIF_ID,
                    CIF_SIG_ID,
                    SPECIMEN_NO,
                    SPECIMEN_SEQ_NO,
                    RECORD_STAT,
                    SIG_TEXT,  
                    FILE_TYPE,
                    STATUS
                )
                VALUES (?, ?, ?, ?, 'N',?,?,'N')
                """;

        jdbcTemplate.update(connection -> {

            var ps = connection.prepareStatement(sql);

            ps.setString(1, cifId);
            ps.setString(2, cifSigId);
            ps.setInt(3, specimenNo);
            ps.setInt(4, specimenSeqNo);
            //ps.setString(5, signature);

            // SIG_TEXT is CLOB
            if (sigText != null) {
                ps.setCharacterStream(
                        5,
                        new StringReader(sigText),
                        sigText.length()
                );
            } else {
                ps.setNull(5, Types.CLOB);
            }
/**
            // SIGN_IMG is BLOB
            if (signImg != null) {
                ps.setBytes(6, signImg);
            } else {
                ps.setNull(6, Types.BLOB);
            }
**/
           ps.setString(6, fileType);

            return ps;
        });
    }

    // Insert passport photograph
    // IMAGE_TEXT is CLOB containing existing Base64 string
    public void insertCustomerImage(
            String cifId,
            int seqNo,
            String cifSigId,
            int specimenSeqNo,
            String fileType,
            String imageText) {

        String sql = """
                INSERT INTO STTM_CUST_IMAGE
                (
                    CUSTOMER_NO,
                    SEQ_NO,
                    IMAGE_TEXT,
                    FILE_TYPE,
                    CIF_SIG_ID,
                    SPECIMEN_SEQ_NO,
                    STATUS
                )
                VALUES (?, ?, ?, ?, ?, ?,'N')
                """;

        jdbcTemplate.update(connection -> {

            var ps = connection.prepareStatement(sql);

            ps.setString(1, cifId);
            ps.setInt(2, 1);

            // IMAGE_TEXT is CLOB: insert Base64 string directly
            if (imageText != null) {
                ps.setCharacterStream(
                        3,
                        new StringReader(imageText),
                        imageText.length()
                );
            } else {
                ps.setNull(3, Types.CLOB);
            }

            ps.setString(4, fileType);
            ps.setString(5, cifSigId);
            ps.setInt(6, specimenSeqNo);

            return ps;
        });
    }

    // Insert account signature details
    public void insertAccountSignature(
            String branch,
            String accNo,
            String cifSigId,
            String sigMsg,
            String sigType,
          //  BigDecimal approvalLimit,
            String soloSufficient,
           // String recordStat,
            String cifSigName) {

        String sql = """
                INSERT INTO SVTM_ACC_SIG_DET
                (
                    BRANCH,
                    ACC_NO,
                    CIF_SIG_ID,
                    SIG_MSG,
                    SIG_TYPE,
                    SOLO_SUFFICIENT,
                    CIF_SIG_NAME,
                    CIFID
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                branch,
                accNo,
                cifSigId,
                sigMsg,
                sigType,
               // approvalLimit,
                soloSufficient,
                //recordStat,
                cifSigName,
                cifSigId
        );
    }
}