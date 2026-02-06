package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.accominfodetail.accominfodetail;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置En,センタ接続装置En,情報転送装置En,情報転送装置ユニットEn,簡易ＲＥEn
 *            から区間情報（至）を取得する永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/11 CWK2-0113 PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class AccomInfoDetailMonitorEquipDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailMonitorEquipDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視装置区間情報（至）取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AccomInfoDetailMonitorEquipDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "AccomInfoDetailMonitorEquipDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =
        "SELECT "
        + HINT
        + " DISTINCT "
        + " SOTI.A_KIKI_CD, " // 機器品名ＣＤ
        + " NVL(SOTI.A_SOT_NM1, '" // 監視装置名称(共有)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30) + "'), "
        + " NVL(SOTI.A_SOT_NM2, '" + PaddingCharConstants.DOUBLE_HYPHEN + "'), " // 監視装置名称(個別)
        + " SOTI.A_GOKI, " // 号器
        + " null, " // センタ接続装置ＩＤ
        + " SOTI.A_XFER_ID, " // 情報転送装置ＩＤ
        + " SOTI.A_XFERUNIT_ID, " // 情報転送装置ユニットＩＤ
        + " NVL(FOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10) + "'), "
        + " NVL(BILL.A_BILL_NM, '" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24) + "'), "
        + " BILL.A_BLRANK_CD, " // ビルランクＣＤ
        + " NVL(SISN.A_SISNKAI_NM, '" // 資産管理会社名称(設備)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + " NVL(SISN2.A_SISNKAI_NM, '" // 資産管理会社名称(ビル)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + ReceptInfoBO.ID_MONITOR // 監視装置En
        + " AS NUM_EN, "
        + " SOTI.A_IP_ADDRESS, " // IPアドレス
        + " SOTI.A_SOTI_IF_CD, " // 設備Ｉ／Ｆ種別
        + " NVL(SOTI.A_BILL_ID, '" + PaddingCharConstants.DOUBLE_HYPHEN + "')" // ビルＩＤ
        + " FROM E_SOTI SOTI, E_STFOOR FOOR, E_KIKIBILL BILL, E_SISNKAI SISN, E_SISNKAI SISN2"
        + " WHERE " // 監視装置En, 設置フロアEn, ビルEn, 資産管理会社En
        + " SOTI.A_FLOOR_CD = FOOR.A_FLOOR_CD (+) " // 設置フロアＣＤ
        + " AND SOTI.A_BILL_ID = BILL.A_BILL_ID (+) " // ビルＩＤ
        + " AND SOTI.A_SISNKAI_CD = SISN.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND BILL.A_SISNKAI_CD = SISN2.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND SOTI.A_SOTI_ID = ? " // 監視装置ＩＤ
        + " AND SOTI.A_GENYOU_FLG = BILL.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND SOTI.A_GENYOU_FLG = SISN.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND BILL.A_GENYOU_FLG = SISN2.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ
        + " UNION "
        + " SELECT "
        + " DISTINCT "
        + " CENT.A_KIKI_CD, " // 機器品名ＣＤ
        + " NVL(CENT.A_CENTER_DIV_C_NM, '" // 監視装置名称(共有)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30) + "'), "
        + " NVL(CENT.A_CENTER_DIV_K_NM, '" + PaddingCharConstants.DOUBLE_HYPHEN + "'), " // 監視装置名称(個別)
        + " CENT.A_GOKI, " // 号器
        + " null, " // センタ接続装置ＩＤ
        + " null, " // 情報転送装置ＩＤ
        + " null, " // 情報転送装置ユニットＩＤ
        + " NVL(FOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10) + "'), "
        + " NVL(BILL.A_BILL_NM, '" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24) + "'), "
        + " BILL.A_BLRANK_CD, " // ビルランクＣＤ
        + " NVL(SISN.A_SISNKAI_NM, '" // 資産管理会社名称(設備)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + " NVL(SISN2.A_SISNKAI_NM, '" // 資産管理会社名称(ビル)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + ReceptInfoBO.ID_CENT // センタ接続装置En
        + " AS NUM_EN, "
        + " CENT.A_IP_ADDRESS, " // IPアドレス
        + " null, " // 設備Ｉ／Ｆ種別
        + " CENT.A_BILL_ID " // ビルＩＤ
        + " FROM "
        + " E_CENTER_DIV CENT, E_STFOOR FOOR, E_KIKIBILL BILL, E_SISNKAI SISN, E_SISNKAI SISN2 "
        + " WHERE " // センタ接続装置En, 設置フロアEn, ビルEn, 資産管理会社En
        + " CENT.A_FLOOR_CD = FOOR.A_FLOOR_CD (+) " // 設置フロアＣＤ
        + " AND CENT.A_BILL_ID = BILL.A_BILL_ID (+) " // ビルＩＤ
        + " AND CENT.A_SISNKAI_CD = SISN.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND BILL.A_SISNKAI_CD = SISN2.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND CENT.A_CENTER_DIV_ID = ? " // 監視装置ＩＤ
        + " AND CENT.A_GENYOU_FLG = BILL.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND CENT.A_GENYOU_FLG = SISN.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND BILL.A_GENYOU_FLG = SISN2.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND CENT.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ
        + " UNION "
        + " SELECT "
        + " DISTINCT "
        + " XF.A_KIKI_CD, " // 機器品名ＣＤ
        + " NVL(XF.A_XFER_CNM, '" // 監視装置名称(共有)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30) + "'), "
        + " NVL(XF.A_XFER_KNM, '" + PaddingCharConstants.DOUBLE_HYPHEN + "'), " // 監視装置名称(個別)
        + " XF.A_GOKI, " // 号器
        + " XF.A_CENTER_DIV_ID, " // センタ接続装置ＩＤ
        + " null, " // 情報転送装置ＩＤ
        + " null, " // 情報転送装置ユニットＩＤ
        + " NVL(FOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10) + "'), "
        + " NVL(BILL.A_BILL_NM, '" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24) + "'), "
        + " BILL.A_BLRANK_CD, " // ビルランクＣＤ
        + " NVL(SISN.A_SISNKAI_NM, '" // 資産管理会社名称(設備)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + " NVL(SISN2.A_SISNKAI_NM, '" // 資産管理会社名称(ビル)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + ReceptInfoBO.ID_XFER // 情報転送装置En
        + " AS NUM_EN, "
        + " null, " // IPアドレス
        + " null, " // 設備Ｉ／Ｆ種別
        + " XF.A_BILL_ID " // ビルＩＤ
        + " FROM "
        + " E_XFER XF, E_STFOOR FOOR, E_KIKIBILL BILL, E_SISNKAI SISN,  E_SISNKAI SISN2 "
        + " WHERE " // 情報転送装置En, 設置フロアEn, ビルEn, 資産管理会社En
        + " XF.A_FLOOR_CD = FOOR.A_FLOOR_CD (+) " // 設置フロアＣＤ
        + " AND XF.A_BILL_ID = BILL.A_BILL_ID (+) " // ビルＩＤ
        + " AND XF.A_SISNKAI_CD = SISN.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND BILL.A_SISNKAI_CD = SISN2.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND XF.A_XFER_ID = ? " // 情報転送装置ＩＤ
        + " AND XF.A_GENYOU_FLG = BILL.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND XF.A_GENYOU_FLG = SISN.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND BILL.A_GENYOU_FLG = SISN2.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ
        + " UNION "
        + " SELECT  "
        + " DISTINCT  "
        + " XFUNI.A_KIKI_CD, " // 機器品名ＣＤ
        + " NVL(XFUNI.A_XFERUNIT_CNM, '" // 監視装置名称(共有)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30) + "'), "
        + " NVL(XFUNI.A_XFERUNIT_KNM, '" + PaddingCharConstants.DOUBLE_HYPHEN + "'), " // 監視装置名称(個別)
        + " XFUNI.A_GOKI, " // 号器
        + " XFUNI.A_CENTER_DIV_ID, " // センタ接続装置ＩＤ
        + " XFUNI.A_XFER_ID, " // 情報転送装置ＩＤ
        + " null, " // 情報転送装置ユニットＩＤ
        + " NVL(FOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10) + "'), "
        + " NVL(BILL.A_BILL_NM, '" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24) + "'), "
        + " BILL.A_BLRANK_CD, " // ビルランクＣＤ
        + " NVL(SISN.A_SISNKAI_NM, '" // 資産管理会社名称(設備)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + " NVL(SISN2.A_SISNKAI_NM, '" // 資産管理会社名称(ビル)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + ReceptInfoBO.ID_XFERUNIT // 情報転送装置ユニットEn
        + " AS NUM_EN, "
        + " null, " // IPアドレス
        + " null, " // 設備Ｉ／Ｆ種別
        + " XFUNI.A_BILL_ID " // ビルＩＤ
        + " FROM "
        + " E_XFERUNIT XFUNI, E_STFOOR FOOR, E_KIKIBILL BILL, E_SISNKAI SISN, E_SISNKAI SISN2 "
        + " WHERE " // 情報転送装置ユニットEn, 設置フロアEn, ビルEn, 資産管理会社En
        + " XFUNI.A_FLOOR_CD = FOOR.A_FLOOR_CD (+) " // 設置フロアＣＤ
        + " AND XFUNI.A_BILL_ID = BILL.A_BILL_ID (+) " // ビルＩＤ
        + " AND XFUNI.A_SISNKAI_CD = SISN.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND BILL.A_SISNKAI_CD = SISN2.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND XFUNI.A_XFERUNIT_ID =  ? " // 情報転送装置ユニットＩＤ
        + " AND XFUNI.A_GENYOU_FLG = BILL.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND XFUNI.A_GENYOU_FLG = SISN.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND BILL.A_GENYOU_FLG = SISN2.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND XFUNI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ
        + " UNION "
        + " SELECT /*+ INDEX(BILL) */ "
        + " DISTINCT  "
        + " KNRE.A_KIKI_CD, " // 機器品名ＣＤ
        + " NVL(KNRE.A_KANNIRE_CNM, '" // 監視装置名称(共有) ＝ 簡易ＲＥ名称(共有)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30) + "'), "
        + " NVL(KNRE.A_KANNIRE_KNM, '" + PaddingCharConstants.DOUBLE_HYPHEN + "'), " // 監視装置名称(個別) ＝ 簡易ＲＥ名称(個別)
        + " KNRE.A_GOKI, " // 号器
        + " null, " // センタ接続装置ＩＤ
        + " null, " // 情報転送装置ＩＤ
        + " null, " // 情報転送装置ユニットＩＤ
        + " NVL(FOOR.A_FLOOR_NM, '" // 設置フロア名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10) + "'), "
        + " NVL(BILL.A_BILL_NM, '" // ビル名称
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24) + "'), "
        + " BILL.A_BLRANK_CD, " // ビルランクＣＤ
        + " NVL(SISN.A_SISNKAI_NM, '" // 資産管理会社名称(設備)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + " NVL(SISN2.A_SISNKAI_NM, '" // 資産管理会社名称(ビル)
        + StringUtil.rightPadding(PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40) + "'), "
        + ReceptInfoBO.ID_KANNIRE // 簡易ＲＥEn
        + " AS NUM_EN, "
        + " KNRE.A_IP_ADDRESS, " // IPアドレス
        + " null, " // 設備Ｉ／Ｆ種別
        + " KNRE.A_BILL_ID " // ビルＩＤ
        + " FROM "
        + " E_KANNIRE KNRE, E_STFOOR FOOR, E_KIKIBILL BILL, E_SISNKAI SISN, E_SISNKAI SISN2 "
        + " WHERE " // 簡易ＲＥEn, 設置フロアEn, ビルEn, 資産管理会社En
        + " KNRE.A_FLOOR_CD = FOOR.A_FLOOR_CD (+) " // 設置フロアＣＤ
        + " AND KNRE.A_BILL_ID = BILL.A_BILL_ID (+) " // ビルＩＤ
        + " AND KNRE.A_SISNKAI_CD = SISN.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND BILL.A_SISNKAI_CD = SISN2.A_SISNKAI_CD (+) " // 資産管理会社ＣＤ
        + " AND KNRE.A_KANNIRE_ID = ? " // 簡易ＲＥＩＤ
        + " AND KNRE.A_GENYOU_FLG = BILL.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND KNRE.A_GENYOU_FLG = SISN.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND BILL.A_GENYOU_FLG = SISN2.A_GENYOU_FLG (+) " // 現用フラグ
        + " AND KNRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON // 現用フラグ
        + " ORDER BY NUM_EN "; // センタ接続装置、情報転送装置、情報転送装置ユニット、監視装置、簡易ＲＥ順

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailMonitorEquipDAO() {
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     * @throws SQLException SQL実行異常
     */
    public Collection select(DBConnection conn, IBusinessObject bo) throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 引継ぎ検索条件
        ReceptInfoBO moniEquBO = (ReceptInfoBO) bo;

        // 監視装置ＩＤを取得
        String moniEquId = moniEquBO.getSotiId();
        // ユーザＩＤ
        String userId = moniEquBO.getUserId();

        // 結果格納(返信)用Collection
        List list = new ArrayList();

        try {
            // SQLのプリコンパイル
            pstmt = conn.prepareStatement(SELECT_SQL);
            // SQLのパラメータ設定
            pstmt.setString(1, moniEquId); //監視装置ＩＤ
            pstmt.setString(2, moniEquId); //センタ接続装置ＩＤ
            pstmt.setString(3, moniEquId); //情報転送装置ＩＤ
            pstmt.setString(4, moniEquId); //情報転送装置ユニットＩＤ
            pstmt.setString(5, moniEquId); //簡易ＲＥＩＤ
            // 処理実行
            rs = pstmt.executeQuery();
            // 抽出結果格納用BO
            AccomInfoDetailBO monEquipSet = new AccomInfoDetailBO();
            if (rs.next()) {
                // ＢＯに結果を格納
                // 機器品名ＣＤ
                if (rs.getBigDecimal(1) == null) {
                    monEquipSet.setMachineNmCd(NullValueConstants.INT_NULL);
                } else {
                    monEquipSet.setMachineNmCd(rs.getBigDecimal(1).intValue());
                }
                // 監視装置名称(共有)
                monEquipSet.setMonitorEquipNm1(rs.getString(2));
                // 監視装置名称(個別）
                monEquipSet.setMonitorEquipNm2(rs.getString(3));
                // 号器
                monEquipSet.setNum(rs.getBigDecimal(4).intValue());
                // センタ接続装置ＩＤ
                monEquipSet.setCenterConEquipId(rs.getString(5));
                // 情報転送装置ＩＤ
                monEquipSet.setInfoTransEquipId(rs.getString(6));
                // 情報転送装置ユニットＩＤ
                monEquipSet.setInfoTransEquipUnitId(rs.getString(7));
                // 設置フロア名称
                monEquipSet.setFloorNm(rs.getString(8));
                // ビル名称
                monEquipSet.setBilNm(rs.getString(9));
                // ビルランクＣＤ
                if (rs.getBigDecimal(10) == null) {
                    monEquipSet.setBilRankCd(NullValueConstants.INT_NULL);
                } else {
                    monEquipSet.setBilRankCd(rs.getBigDecimal(10).intValue());
                }
                // 資産管理会社名称(設備)
                monEquipSet.setAsstManageNmEquip(rs.getString(11));
                // 資産管理会社名称(ビル)
                monEquipSet.setAsstManageNmBill(rs.getString(12));
                // En識別ID
                if (rs.getBigDecimal(13) == null) {
                    monEquipSet.setEnDistingId(NullValueConstants.INT_NULL);
                } else {
                    monEquipSet.setEnDistingId(rs.getBigDecimal(13).intValue());
                }
                // IPアドレス
                if (rs.getString(14) == null) {
                    monEquipSet.setIpAddress("");
                } else {
                    monEquipSet.setIpAddress(rs.getString(14));
                }
                // 設備Ｉ／Ｆ種別
                if (rs.getBigDecimal(15) == null) {
                    monEquipSet.setSotiIFCD(NullValueConstants.INT_NULL);
                } else {
                    monEquipSet.setSotiIFCD(rs.getBigDecimal(15).intValue());
                }
                // ビルＩＤ
                monEquipSet.setBillId(rs.getString(16));

                if (MHH.isDebug()) {
                    MHH.debug("センタ接続装置(" + ReceptInfoBO.ID_CENT
                        + ")：情報転送装置(" + ReceptInfoBO.ID_XFER
                        + ")：情報転送装置ユニット(" + ReceptInfoBO.ID_XFERUNIT
                        + ")：監視装置(" + ReceptInfoBO.ID_MONITOR
                        + ")：簡易ＲＥ(" + ReceptInfoBO.ID_KANNIRE
                        + ")：抽出Ｅｎ = " + monEquipSet.getEnDistingId());
                }
                // 結果格納用CollectionにＤＢ検索結果オブジェクトを格納
                list.add(monEquipSet);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(userId, e);
                    throw e;
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(userId, e);
                    throw e;
                }
            }
        }
        return list;
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setUserId(userId);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: AccomInfoDetailMonitorEquipDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
