package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 差分の監視装置テーブルに追加分（RE）を登録するクラスです。</p>
 * <p>[詳 細] ES_SOTIテーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class EsSotiInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsSotiInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置テーブル追加分機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "EsSotiInsertReDAO");

    /**
     * 登録用の SQL 文です。
     */
    private String insertSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param userId ユーザID
     */
    public EsSotiInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatWkSchemaNm("ES_SOTI "));
        bf.append("( ");
        bf.append   ("A_KSOUCHI_RID, ");        // 監視装置履歴ＩＤ
        bf.append   ("A_XFER_ID, ");            // 情報転送装置ＩＤ
        bf.append   ("A_XFERUNIT_ID, ");        // 情報転送装置ユニットＩＤ
        bf.append   ("A_SOTI_ID, ");            // 監視装置ＩＤ
        bf.append   ("A_SITEN_CD, ");           // ブロック支店ＣＤ
        bf.append   ("A_EIGYO_CD, ");           // 県域支店ＣＤ
        bf.append   ("A_SC_CD, ");              // サービスセンタＣＤ
        bf.append   ("A_BILL_ID, ");            // ビルＩＤ
        bf.append   ("A_FLOOR_CD, ");           // 設置フロアＣＤ
        bf.append   ("A_SOT_NM1, ");            // 監視装置名称(共有）
        bf.append   ("A_SOT_NM2, ");            // 監視装置名称(個別）
        bf.append   ("A_GOKI, ");               // 号器
        bf.append   ("A_SOTIGN_CD, ");          // 装置群ＣＤ
        bf.append   ("A_SOTISBT_CD, ");         // 装置種別群ＣＤ
        bf.append   ("A_SOTIKBN_CD, ");         // 装置区分ＣＤ
        bf.append   ("A_KIKI_CD, ");            // 機器品名ＣＤ
        bf.append   ("A_SEIGYOGRP_CD, ");       // 制御設備グループＣＤ
        bf.append   ("A_SIKENGRP_CD, ");        // 試験設備グループＣＤ
        bf.append   ("A_SINDANGRP_CD, ");       // 診断設備グループＣＤ
        bf.append   ("A_SOTI_IF_CD, ");         // 設備Ｉ／Ｆ種別
        bf.append   ("A_SERIAL_CH_NO, ");       // シリアルチャネル番号
        bf.append   ("A_IP_ADDRESS, ");         // ＩＰアドレス
        bf.append   ("A_SISNKAI_CD, ");         // 資産管理会社ＣＤ
        bf.append   ("A_SISNJGHB_CD, ");        // 資産管理事業本部ＣＤ
        bf.append   ("A_SISNJGBU_CD, ");        // 資産管理事業部ＣＤ
        bf.append   ("A_SISNJGSH_CD, ");        // 資産管理事業所ＣＤ
        bf.append   ("A_UNIT_SU, ");            // ユニット数
        bf.append   ("A_UNIT_SYU_MDT, ");       // ユニット数取得日時
        bf.append   ("A_SINSETU_FLG, ");        // 新設中試験モードフラグ
        bf.append   ("A_RELAY_FLG, ");          // リレー制御有無フラグ
        bf.append   ("A_UNYO_FROM_DT, ");       // 運用開始日時
        bf.append   ("A_GENYOU_FLG, ");         // 現用フラグ
        bf.append   ("A_YUKO_FROM_DT, ");       // 有効開始日時
        bf.append   ("A_YUKO_END_DT, ");        // 有効終了日時
        bf.append   ("A_DATA_TIMESTANP, ");     // データ作成日時
        bf.append   ("A_REC_TIMESTAMP, ");      // レコード更新日時
        bf.append   ("A_REC_UPDATE_ID, ");      // レコード更新者
        bf.append   ("A_DATA_SA_ID, ");
        bf.append   ("A_KANSI_IRAI_ID, ");
        bf.append   ("A_DATA_SA_FLG, ");        // データ作成フラグ
        bf.append   ("A_DATA_SAKUSEI_ID ) ");   // データ作成要求管理ID
        bf.append("VALUES ( ");
        bf.append   ("?, ");      // 監視装置履歴ＩＤ
        bf.append   ("?, ");      // 情報転送装置ＩＤ
        bf.append   ("?, ");      // 情報転送装置ユニットＩＤ
        bf.append   ("?, ");      // 監視装置ＩＤ
        bf.append   ("?, ");      // ブロック支店ＣＤ
        bf.append   ("?, ");      // 県域支店ＣＤ
        bf.append   ("?, ");      // サービスセンタＣＤ
        bf.append   ("?, ");      // ビルＩＤ
        bf.append   ("?, ");      // 設置フロアＣＤ
        bf.append   ("?, ");      // 監視装置名称（共有）
        bf.append   ("?, ");      // 監視装置名称（個別）
        bf.append   ("?, ");      // 号器
        bf.append   ("?, ");      // 装置群ＣＤ
        bf.append   ("?, ");      // 装置種別群ＣＤ
        bf.append   ("?, ");      // 装置区分ＣＤ
        bf.append   ("?, ");      // 機器品名ＣＤ
        bf.append   ("?, ");      // 制御設備グループＣＤ
        bf.append   ("?, ");      // 試験設備グループＣＤ
        bf.append   ("?, ");      // 診断設備グループＣＤ
        bf.append   ("?, ");      // 設備Ｉ／Ｆ種別
        bf.append   ("?, ");      // シリアルチャネル番号
        bf.append   ("?, ");      // ＩＰアドレス
        bf.append   ("?, ");      // 資産管理会社ＣＤ
        bf.append   ("?, ");      // 資産管理事業本部ＣＤ
        bf.append   ("?, ");      // 資産管理事業部ＣＤ
        bf.append   ("?, ");      // 資産管理事業所ＣＤ
        bf.append   ("?, ");      // ユニット数
        bf.append   ("?, ");      // ユニット数取得日時
        bf.append   ("?, ");      // 新設中試験モードフラグ
        bf.append   ("?, ");      // リレー制御有無フラグ
        bf.append   ("?, ");      // 運用開始日時
        bf.append   ("?, ");      // 現用フラグ
        bf.append   ("?, ");      // 有効開始日時
        bf.append   ("?, ");      // 有効終了日時
        bf.append   ("?, ");      // データ作成日時
        bf.append   ("?, ");      // レコード更新日時
        bf.append   ("?, ");      // レコード更新者
        bf.append   ("?, ");      // データ作成要求ＩＤ
        bf.append   ("?, ");      // 監視依頼ＩＤ
        bf.append   ("?, ");      // データ作成フラグ
        bf.append   ("?) ");      // データ作成要求管理ID

        insertSQL = bf.toString();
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
        int index = 0;
        EsSotiBO esSotiBo = (EsSotiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);
            pstmt.setBigDecimal(++index , esSotiBo.getKsouchiRid());               // 監視装置履歴ＩＤ
            pstmt.setString(++index , esSotiBo.getXferId());                       // 情報転送装置ＩＤ
            pstmt.setString(++index , esSotiBo.getXferunitId());                   // 情報転送装置ユニットＩＤ
            pstmt.setString(++index , esSotiBo.getSotiId());                       // 監視装置ＩＤ
            pstmt.setBigDecimal(++index , esSotiBo.getSitenCd());                  // ブロック支店ＣＤ
            pstmt.setBigDecimal(++index , esSotiBo.getEigyoCd());                  // 県域支店ＣＤ
            pstmt.setBigDecimal(++index , esSotiBo.getScCd());                     // サービスセンタＣＤ
            pstmt.setString(++index , esSotiBo.getBillId());                       // ビルＩＤ
            pstmt.setBigDecimal(++index , esSotiBo.getFloorCd());                  // 設置フロアＣＤ
            pstmt.setString(++index, esSotiBo.getSotNm1());                        // 監視装置名称(共有）
            pstmt.setString(++index, esSotiBo.getSotNm2());                        // 監視装置名称(個別）
            pstmt.setBigDecimal(++index, esSotiBo.getGoki());                      // 号器
            pstmt.setBigDecimal(++index, esSotiBo.getSotignCd());                  // 装置群ＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getSotisbtCd());                 // 装置種別群ＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getSotikbnCd());                 // 装置区分ＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getKikiCd());                    // 機器品名ＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getSeigyogrpCd());               // 制御設備グループＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getSikengrpCd());                // 試験設備グループＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getSindangrpCd());               // 診断設備グループＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getSotiIfCd());                  // 設備Ｉ／Ｆ種別
            pstmt.setBigDecimal(++index, esSotiBo.getSerialChNo());                // シリアルチャネル番号
            pstmt.setString(++index, esSotiBo.getIpAddress());                     // ＩＰアドレス
            pstmt.setBigDecimal(++index, esSotiBo.getSisnkaiCd());                 // 資産管理会社ＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getSisnjghbCd());                // 資産管理事業本部ＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getSisnjgbuCd());                // 資産管理事業部ＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getSisnjgshCd());                // 資産管理事業所ＣＤ
            pstmt.setBigDecimal(++index, esSotiBo.getUnitSu());                    // ユニット数
            pstmt.setDate(++index, (Date) esSotiBo.getUnitSyuMdt());               // ユニット数取得日時
            pstmt.setBigDecimal(++index, esSotiBo.getSinsetuFlg());                // 新設中試験モードフラグ
            pstmt.setBigDecimal(++index, esSotiBo.getRelayFlg());                  // リレー制御有無フラグ
            pstmt.setDate(++index, (Date) esSotiBo.getUnyoFromDt());               // 運用開始日時
            pstmt.setBigDecimal(++index, esSotiBo.getGenyouFlg());                 // 現用フラグ
            pstmt.setTimestamp(++index, (Timestamp) esSotiBo.getYukoFromDt());     // 有効開始日時
            pstmt.setTimestamp(++index, (Timestamp) esSotiBo.getYukoEndDt());      // 有効終了日時
            pstmt.setTimestamp(++index, (Timestamp) esSotiBo.getDataTimestanp());  // データ作成日時
            pstmt.setTimestamp(++index, (Timestamp) esSotiBo.getRecTimestamp());   // レコード更新日時
            pstmt.setString(++index, esSotiBo.getRecUpdateId());                   // レコード更新者
            pstmt.setLong(++index, esSotiBo.getDataSaId());                  // データ作成要求ＩＤ
            pstmt.setLong(++index, esSotiBo.getKansiIraiId());               // 監視依頼ＩＤ
            pstmt.setInt(++index, esSotiBo.getDataSaFlg());                 // データ作成フラグ
            pstmt.setLong(++index , esSotiBo.getDataSakuseiId());                  // データ作成要求管理ID

            // 処理実行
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
 * $Log: EsSotiInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
