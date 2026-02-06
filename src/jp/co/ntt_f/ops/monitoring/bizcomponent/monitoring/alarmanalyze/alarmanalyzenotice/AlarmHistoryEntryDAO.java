package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報履歴登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class AlarmHistoryEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmHistoryEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "AlarmHistoryEntryDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =

        "INSERT " + HINT
        + "    INTO E_KEIHOR ("
        + "    A_KEIHO_ID,"
        + "    A_HE_HU_FLG,"
        + "    A_KHAFU_DT,"
        + "    A_SITEN_CD,"
        + "    A_SITEN_RID,"
        + "    A_EIGYO_CD,"
        + "    A_EIGYO_RID,"
        + "    A_SC_CD,"
        + "    A_SC_RID,"
        + "    A_BILL_ID,"
        + "    A_BILL_RID,"
        + "    A_BLRANK_CD,"
        + "    A_FLOOR_CD,"
        + "    A_FLOOR_NM,"
        + "    A_SOTI_ID,"
        + "    A_KSOUCHI_RID,"
        + "    A_SISNKAI_BK_RID,"
        + "    A_SISNKAI_SO_CD,"
        + "    A_SISNKAI_SO_RID,"
        + "    A_SISNJGHB_CD,"
        + "    A_SISNJGBU_CD,"
        + "    A_SISNJGSH_CD,"
        + "    A_SISNJGSH_RID,"
        + "    A_MB_FLG,"
        + "    A_KEIHOU_CD,"
        + "    A_KEIHOU_NM,"
        + "    A_KEIHOUSBT_CD,"
        + "    A_KEIHOUSBT_NM,"
        + "    A_TIKITANSISBT_CD,"
        + "    A_KEIHODT_SBT,"
        + "    A_KEIHO_SIBT_CD,"
        + "    A_KEIHO_SIST_CD,"
        + "    A_TAIOUBUNRUI_CD,"
        + "    A_TAIOUBUNRUI_NM,"
        + "    A_TIDENMSK_FLG,"
        + "    A_TIDENMATI_FLG,"
        + "    A_TIDENMSKC_FLG,"
        + "    A_KEIHO_MSK_FLG,"
        + "    A_KEIHO_MSKC_FLG,"
        + "    A_BKEI_FLG,"
        + "    A_SINSETU_FLG,"
        + "    A_RESIKEN_FLG,"
        + "    A_SIKEN_FLG,"
        + "    A_ENSIKEN_FLG,"
        + "    A_TUSHINC_FLG,"
        + "    A_HOUDENMATI_FLG,"
        + "    A_HOUDEN_FLG,"
        + "    A_TAIOCYU_FLG,"
        + "    A_YOKUKAISBT_CD,"
        + "    A_YOKUKAI_MDT,"
        + "    A_UNIT_SU,"
        + "    A_KYOYU_FLG,"
        + "    A_MIKAKU_FLG,"
        + "    A_GEN_ID,"
        + "    A_KEISOKU_GID,"
        + "    A_REC_TIMESTAMP,"
        + "    A_REC_UPDATE_ID)"
        + " VALUES"
        + "    (?,?,?,?,?,?,?,?,?,?,"
        + "     ?,?,?,?,?,?,?,?,?,?,"
        + "     ?,?,?,?,?,?,?,?,?,?,"
        + "     ?,?,?,?,?,?,?,?,?,?,"
        + "     ?,?,?,?,?,?,?,?,?,?,"
        + "     ?,?,?,?,?,SYSDATE,?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AlarmHistoryEntryDAO(String newUserId) {
        super (FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        return INSERT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        AbstractEditAlarmInfoGroup recvAlarmInfoBO = (AbstractEditAlarmInfoGroup)bo;
        // 警報情報を取得します。
        AbstractAlarmInfoGroup alarmInfoBO = recvAlarmInfoBO.getAlarmInfoGroup();

        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        psw.setLongNull(1, recvAlarmInfoBO.getKeihoId());                 // 警報情報・警報ＩＤを設定します。
        psw.setIntNull(2, recvAlarmInfoBO.getHanteiHeHuFlg());            // 警報情報・判定後発生・復旧フラグを設定します。
        psw.setTimestamp(3, recvAlarmInfoBO.getTourokuMdt());             // 警報情報・登録日時を設定します。
        psw.setShortNull(4, alarmInfoBO.getSitenCd().getValue());         // 警報情報・ブロック支店ＣＤを設定します。
        psw.setLongNull(5, alarmInfoBO.getSitenRid().getValue());         // 警報情報・ブロック支店履歴ＩＤを設定します。
        psw.setShortNull(6, alarmInfoBO.getEigyoCd().getValue());         // 警報情報・県域支店ＣＤを設定します。
        psw.setLongNull(7, alarmInfoBO.getEigyoCd().getValue());          // 警報情報・県域支店履歴ＩＤを設定します。
        psw.setShortNull(8, alarmInfoBO.getScCd().getValue());            // 警報情報・サービスセンタＣＤを設定します。
        psw.setLongNull(9, alarmInfoBO.getScRid().getValue());            // 警報情報・サービスセンタ履歴ＩＤを設定します。
        psw.setString(10, alarmInfoBO.getBillId().getValue());            // 警報情報・ビルＩＤを設定します。
        psw.setLongNull(11, alarmInfoBO.getBillRid().getValue());         // 警報情報・ビル履歴ＩＤを設定します。
        psw.setByteNull(12, alarmInfoBO.getBlrankCd().getValue());        // 警報情報・ビルランクＣＤを設定します。
        psw.setShortNull(13, alarmInfoBO.getFloorCd().getValue());        // 警報情報・設置フロアＣＤを設定します。
        psw.setString(14, alarmInfoBO.getFloorNm().getValue());           // 警報情報・設置フロア名称を設定します。
        psw.setString(15, alarmInfoBO.getSotiId().getValue());            // 警報情報・監視装置ＩＤを設定します。
        psw.setLongNull(16, alarmInfoBO.getKsouchiRid().getValue());      // 警報情報・監視装置履歴ＩＤを設定します。
        psw.setLongNull(17, alarmInfoBO.getSisnkaiBkRid().getValue());    // 警報情報・資産管理会社履歴ＩＤ(ビル)を設定します。
        psw.setShortNull(18, alarmInfoBO.getSisnkaiSoCd().getValue());    // 警報情報・資産管理会社ＣＤ(装置)を設定します。
        psw.setLongNull(19, alarmInfoBO.getSisnkaiSoRid().getValue());    // 警報情報・資産管理会社履歴ＩＤ(装置)を設定します。
        psw.setShortNull(20, alarmInfoBO.getSisnjghbCd().getValue());     // 警報情報・資産管理事業本部ＣＤを設定します。
        psw.setShortNull(21, alarmInfoBO.getSisnjgbuCd().getValue());     // 警報情報・資産管理事業部ＣＤを設定します。
        psw.setIntNull(22, alarmInfoBO.getSisnjgshCd().getValue());       // 警報情報・資産管理事業所ＣＤを設定します。
        psw.setLongNull(23, alarmInfoBO.getSisnjgshRid().getValue());     // 警報情報・資産管理事業所履歴ＩＤを設定します。
        psw.setByteNull(24, alarmInfoBO.getMbFlg().getValue());           // 警報情報・Ｍ系・簡易ＲＥ識別フラグを設定します。
        psw.setIntNull(25, alarmInfoBO.getKeihouCd().getValue());         // 警報情報・警報内容ＣＤを設定します。
        psw.setString(26, recvAlarmInfoBO.getEditKeihouNm());             // 警報情報・警報内容名称を設定します。
        psw.setShortNull(27, alarmInfoBO.getKeihouSbtCd().getValue());    // 警報情報・警報種別ＣＤを設定します。
        psw.setString(28, alarmInfoBO.getKeihouSbtNm().getValue());       // 警報情報・警報種別名称を設定します。
        psw.setShortNull(29, alarmInfoBO.getTikitansiSbtCd().getValue()); // 警報情報・地気端子識別ＣＤを設定します。
        psw.setByteNull(30, alarmInfoBO.getKeihodtSbt().getValue());      // 警報情報・警報日時識別を設定します。
        psw.setByteNull(31, alarmInfoBO.getKeihoSibtCd().getValue());     // 警報情報・警報識別ＣＤを設定します。
        psw.setByteNull(32, alarmInfoBO.getKeihoSistCd().getValue());     // 警報情報・警報識別詳細ＣＤを設定します。
        psw.setShortNull(33, alarmInfoBO.getTaioubunruiCd().getValue());  // 警報情報・対応分類ＣＤを設定します。
        psw.setString(34, alarmInfoBO.getTaioubunruiNm().getValue());     // 警報情報・対応分類名称を設定します。
        psw.setByteNull(35, alarmInfoBO.getTidenMskFlg().getValue());     // 警報情報・停電マスクフラグを設定します。
        psw.setIntNull(36, recvAlarmInfoBO.getTidenmatiFlg());            // 警報情報・停電待ちフラグを設定します。
        psw.setIntNull(37, recvAlarmInfoBO.getTidenMskcFlg());            // 警報情報・停電マスク中フラグを設定します。
        psw.setByteNull(38, alarmInfoBO.getKeihoMskFlg().getValue());     // 警報情報・警報マスクフラグを設定します。
        psw.setIntNull(39, recvAlarmInfoBO.getKeihoMskcFlg());            // 警報情報・警報マスク中フラグを設定します。
        psw.setIntNull(40, recvAlarmInfoBO.getBkeiFlg());                 // 警報情報・Ｂ系マスク中フラグを設定します。
        psw.setIntNull(41, alarmInfoBO.getSinsetuFlg().getValue());       // 警報情報・新設中試験モードフラグを設定します。
        psw.setIntNull(42, recvAlarmInfoBO.getReSikenFlg());              // 警報情報・ＲＥ試験中フラグを設定します。
        psw.setIntNull(43, recvAlarmInfoBO.getSikenFlg());                // 警報情報・装置試験中フラグを設定します。
        psw.setIntNull(44, recvAlarmInfoBO.getEnSikenFlg());              // 警報情報・遠隔試験中フラグを設定します。
        psw.setIntNull(45, recvAlarmInfoBO.getTushincFlg());              // 警報情報・通信異常マスク中フラグを設定します。
        psw.setIntNull(46, recvAlarmInfoBO.getHoudenmatiFlg());           // 警報情報・放電待ちフラグを設定します。
        psw.setIntNull(47, recvAlarmInfoBO.getHoudenFlg());               // 警報情報・放電マスク中フラグを設定します。
        psw.setIntNull(48, recvAlarmInfoBO.getTaiocyuFlg());              // 警報情報・対応中フラグを設定します。
        psw.setIntNull(49, recvAlarmInfoBO.getYokukaiSbtCd());            // 警報情報・抑止解除識別ＣＤを設定します。
        psw.setTimestamp(50, recvAlarmInfoBO.getYokukaiMdt());            // 警報情報・確認決定日時を設定します。
        psw.setShortNull(51, alarmInfoBO.getUnitSu().getValue());         // 警報情報・ユニット数を設定します。
        psw.setIntNull(52, recvAlarmInfoBO.getKyoyuFlg());                // 警報情報・共有フラグを設定します。
        psw.setIntNull(53, recvAlarmInfoBO.getMikakuFlg());               // 警報情報・配信対象区分を設定します。
        psw.setLongNull(54, recvAlarmInfoBO.getHAKeihoId());              // 警報情報・発生警報ＩＤ
        psw.setLongNull(55, recvAlarmInfoBO.getKeisokuGid());             // 警報情報・警報計測値グループＩＤを設定します。
        psw.setString(56, recvAlarmInfoBO.getRecUpdateId());              // 警報情報・レコード更新者を設定します。

        return ps;
    }

}

/*
 * $Log: AlarmHistoryEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
