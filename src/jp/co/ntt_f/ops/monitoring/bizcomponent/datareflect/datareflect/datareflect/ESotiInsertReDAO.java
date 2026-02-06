package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractSchemaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置を追加するクラスです。</p>
 * <p>[詳 細] テーブル登録クラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class ESotiInsertReDAO extends AbstractSchemaDAO implements IInsertDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ESotiInsertReDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置追加機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "ESotiInsertReDAO");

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
    public ESotiInsertReDAO(BusinessComponentContext context, String userId) {
        super(context, FUNCTION_NAME, userId);

        StringBuffer bf = new StringBuffer();
        bf.append("INSERT ");
        bf.append(HINT + " ");
        bf.append("INTO ");
        bf.append   (concatKanshiSchemaNm("E_SOTI "));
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
        bf.append   ("A_REC_UPDATE_ID) ");      // レコード更新者
        bf.append("SELECT ");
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
        bf.append   ("'" + FunctionConstants.DATA_REFLECT_ID + "' ");             // レコード更新者
        bf.append("FROM ");
        bf.append   (concatWkSchemaNm("ES_SOTI "));
        bf.append("WHERE ");
        bf.append   ("A_DATA_SAKUSEI_ID = ? "); // データ作成要求管理ＩＤ
        bf.append   ("AND ");
        bf.append   ("A_DATA_SA_FLG IN (" + DataSaFlgConstants.INSERT + ",");
        bf.append                          (DataSaFlgConstants.AFTER_UPDATE + " ) ");   // データ作成フラグ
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

        DataSakuseiBO reqBo = (DataSakuseiBO)bo;

        try {
            pstmt = conn.prepareStatement(insertSQL);

            pstmt.setLong(1, reqBo.getDataSakuseiId());     // データ作成要求管理ＩＤ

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
 * $Log: ESotiInsertReDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
