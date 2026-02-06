package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;


/**
 * <p>[概 要] 機器設置ビル管理テーブルにデータを追加する永続化クラスです。</p>
 * <p>[詳 細] TW_KIKIBILLテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class TwKikibillInsertDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TwKikibillInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "機器設置ビル管理テーブルデータ追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "TwKikibillInsertDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSql;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public TwKikibillInsertDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("TW_KIKIBILL "));
        bf.append("( ");
        bf.append   ("C_REC_ID, ");                          // レコードID
        bf.append   ("C_TIMESTAMP, ");                       // タイムスタンプ
        bf.append   ("C_DELETE_FLG, ");                      // 削除済フラグ
        bf.append   ("C_SITEN_CD, ");                        // ブロック支店コード
        bf.append   ("C_EIGYO_CD, ");                        // 県域支店コード
        bf.append   ("C_SC_CD, ");                           // サービスセンタコード
        bf.append   ("C_BILLGRP_ID, ");                      // ビルグループID(レコードID)
        bf.append   ("C_SIKITI_CD, ");                       // 敷地コード
        bf.append   ("C_TOU_CD, ");                          // 棟コード
        bf.append   ("C_BILL_NM, ");                         // ビル名称
        bf.append   ("C_YOMIGANA_NM, ");                     // 読み仮名
        bf.append   ("C_SYOZAI_NM, ");                       // 所在地
        bf.append   ("C_SYOZAI_KANA, ");                     // 所在地読み仮名
        bf.append   ("C_IDO, ");                             // 緯度
        bf.append   ("C_KEIDO, ");                           // 経度
        bf.append   ("C_RENRAKU_TEL1, ");                    // 連絡先(TEL)
        bf.append   ("C_RENRAKU_TEL2, ");                    // 他ビル収容連絡先(TEL)
        bf.append   ("C_MAIN_TEL, ");                        // 代表電話番号
        bf.append   ("C_SETUBI_FLG, ");                      // 設備保有フラグ
        bf.append   ("C_BLRANK_CD, ");                       // ビルランクコード
        bf.append   ("C_BLKEITAI_CD, ");                     // ビル形態コード
        bf.append   ("C_HZ_BAND_CD, ");                      // 周波数帯域コード
        bf.append   ("C_SISNKAI_CD, ");                      // 資産管理会社コード
        bf.append   ("C_SISNJGHB_CD, ");                     // 資産管理事業本部コード
        bf.append   ("C_SISNJGBU_CD, ");                     // 資産管理事業部コード
        bf.append   ("C_SISNJGSH_CD, ");                     // 資産管理事業所コード
        bf.append   ("C_HOSYKBN_CD, ");                      // 設備保守契約区分コード
        bf.append   ("C_HOSYSYOSAI_CD, ");                   // 設備保守契約詳細コード
        bf.append   ("C_KYKSOTIGRP_CD, ");                   // 契約装置品名グループコード
        bf.append   ("C_KYKSOTI_CD, ");                      // 契約装置品名コード
        bf.append   ("C_DENRYOKU_ID, ");                     // 電力会社ID(レコードID)
        bf.append   ("C_REN_PTN_ID1, ");                     // 要請者パターンID
        bf.append   ("C_REN_PTN_ID2, ");                     // 駆付者パターンID
        bf.append   ("C_REN_PTN_ID3, ");                     // その他パターンID
        bf.append   ("C_YOBI1, ");                           // 予備1
        bf.append   ("C_YOBI2, ");                           // 予備2
        bf.append   ("C_INSERT_UID, ");                      // 登録ユーザＩＤ
        bf.append   ("C_INSERT_DT, ");                       // 登録日時
        bf.append   ("C_UPDATE_UID, ");                      // 更新ユーザＩＤ
        bf.append   ("C_UPDATE_DT, ");                       // 更新日時
        bf.append   ("C_DATA_SA_ID, ");                      // データ作成要求ＩＤ
        bf.append   ("C_KANSI_IRAI_ID, ");                   // 監視依頼ＩＤ
        bf.append   ("C_DATA_SA_FLG, ");                     // データ作成フラグ
        bf.append   ("C_DATA_SAKUSEI_ID ");                  // データ作成要求管理ID
        bf.append(")VALUES( ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("TO_DATE(? ,'" + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "'), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("HEXTORAW(?), ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("?, ");
        bf.append   ("TO_DATE(? ,'YYYY-MM-DD'), ");
        bf.append   ("?, ");
        bf.append   ("TO_DATE(? ,'YYYY-MM-DD'), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?), ");
        bf.append   ("TO_NUMBER(?) ");
        bf.append(") ");
        insertSql = bf.toString();
    }

    /**
     * <p>[概 要] 登録処理を行なうメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 登録件数
     * @throws SQLException データベースアクセスエラーの場合
     */
    public int insert(DBConnection conn, IBusinessObject bo)
            throws SQLException {
        PreparedStatement pstmt = null;

        int count = 0;

        TwKikiBillBO kikiBo = (TwKikiBillBO)bo;
        try {
            pstmt = conn.prepareStatement(insertSql);

            pstmt.setString(1 , kikiBo.getRecId());                 // レコードID
            pstmt.setString(2 , kikiBo.getTimestamp());             // タイムスタンプ
            pstmt.setString(3 , kikiBo.getDeleteFlg());             // 削除済フラグ
            pstmt.setString(4 , kikiBo.getSitenCd());               // ブロック支店コード
            pstmt.setString(5 , kikiBo.getEigyoCd());               // 県域支店コード
            pstmt.setString(6 , kikiBo.getScCd());                  // サービスセンタコード
            pstmt.setString(7 , kikiBo.getBillgrpId());             // ビルグループID(レコードID)
            pstmt.setString(8 , kikiBo.getSikitiCd());              // 敷地コード
            pstmt.setString(9 , kikiBo.getTouCd());                 // 棟コード
            pstmt.setString(10, kikiBo.getBillNm());                // ビル名称
            pstmt.setString(11, kikiBo.getBillKana());              // 読み仮名
            pstmt.setString(12, kikiBo.getSyozaiNm());              // 所在地
            pstmt.setString(13, kikiBo.getSyozaiKana());            // 所在地読み仮名
            pstmt.setString(14, kikiBo.getIdo());                   // 緯度
            pstmt.setString(15, kikiBo.getKeido());                 // 経度
            pstmt.setString(16, kikiBo.getRenrakuTel1());           // 連絡先(TEL)
            pstmt.setString(17, kikiBo.getRenrakuTel2());           // 他ビル収容連絡先(TEL)
            pstmt.setString(18, kikiBo.getMainTel());               // 代表電話番号
            pstmt.setString(19, kikiBo.getSetubiFlg());             // 設備保有フラグ
            pstmt.setString(20, kikiBo.getBlrankCd());              // ビルランクコード
            pstmt.setString(21, kikiBo.getBlkeitaiCd());            // ビル形態コード
            pstmt.setString(22, kikiBo.getHzBandCd());              // 周波数帯域コード
            pstmt.setString(23, kikiBo.getSisnkaiCd());             // 資産管理会社コード
            pstmt.setString(24, kikiBo.getSisnjghbCd());            // 資産管理事業本部コード
            pstmt.setString(25, kikiBo.getSisnjgbuCd());            // 資産管理事業部コード
            pstmt.setString(26, kikiBo.getSisnjgshCd());            // 資産管理事業所コード
            pstmt.setString(27, kikiBo.getHosykbnCd());             // 設備保守契約区分コード
            pstmt.setString(28, kikiBo.getHosysyosaiCd());          // 設備保守契約詳細コード
            pstmt.setString(29, kikiBo.getKyksotigrpCd());          // 契約装置品名グループコード
            pstmt.setString(30, kikiBo.getKyksotiCd());             // 契約装置品名コード
            pstmt.setString(31, kikiBo.getDenryokuId());            // 電力会社ID(レコードID)
            pstmt.setString(32, kikiBo.getRenPtnId1());             // 要請者パターンID
            pstmt.setString(33, kikiBo.getRenPtnId2());             // 駆付者パターンID
            pstmt.setString(34, kikiBo.getRenPtnId3());             // その他パターンID
            pstmt.setString(35, kikiBo.getYobi1());                 // 予備1
            pstmt.setString(36, kikiBo.getYobi2());                 // 予備2
            pstmt.setString(37, kikiBo.getInsertUid());             // 登録ユーザＩＤ
            pstmt.setString(38, kikiBo.getInsertDt());              // 登録日時
            pstmt.setString(39, kikiBo.getUpdateUid());             // 更新ユーザＩＤ
            pstmt.setString(40, kikiBo.getUpdateDt());              // 更新日時
            pstmt.setLong(41, kikiBo.getDataSaId());              // データ作成要求ＩＤ
            pstmt.setLong(42, kikiBo.getKansiIraiId());           // 監視依頼ＩＤ
            pstmt.setLong(43, kikiBo.getDataSaFlg());             // データ作成フラグ
            pstmt.setLong(44, kikiBo.getDataSakuseiId());         // データ作成要求管理ID

            // 追加処理実行
            count = pstmt.executeUpdate();

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(e);
                }
            }
        }
        return count;
    }

}

/*
 * $Log: TwKikibillInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
