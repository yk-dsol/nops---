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
 * <p>[概 要] 発生中警報登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class UdgenAlarmEntryDAO extends AbstractInsertDAO {


    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "UdgenAlarmEntryDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =

        "INSERT " + HINT
        + "    INTO E_KEIHO ("
        + "    A_KEIHO_ID,"
        + "    A_KHATU_DT,"
        + "    A_SITEN_CD,"
        + "    A_EIGYO_CD,"
        + "    A_SC_CD,"
        + "    A_BILL_ID,"
        + "    A_BLRANK_CD,"
        + "    A_FLOOR_CD,"
        + "    A_FLOOR_NM,"
        + "    A_XFER_ID,"
        + "    A_SOTI_ID,"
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
        + "    A_MB_FLG,"
        + "    A_TIDENMSK_FLG,"
        + "    A_TIDENMSKC_FLG,"
        + "    A_KEIHO_MSK_FLG,"
        + "    A_KEIHO_MSKC_FLG,"
        + "    A_SINSETU_FLG,"
        + "    A_ENSIKEN_FLG,"
        + "    A_TUSHINC_FLG,"
        + "    A_HOUDEN_FLG,"
        + "    A_KYOYU_FLG,"
        + "    A_KEISOKU_GID,"
        + "    A_REC_TIMESTAMP,"
        + "    A_REC_UPDATE_ID)"
        + " VALUES"
        + "    (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,SYSDATE,?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public UdgenAlarmEntryDAO(String newUserId) {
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
        psw.setTimestamp(2, recvAlarmInfoBO.getTourokuMdt());             // 警報情報・登録日時を設定します。

        psw.setShortNull(3, alarmInfoBO.getSitenCd().getValue());         // 警報情報・ブロック支店ＣＤ
        psw.setShortNull(4, alarmInfoBO.getEigyoCd().getValue());         // 警報情報・県域支店ＣＤ
        psw.setShortNull(5, alarmInfoBO.getScCd().getValue());            // 警報情報・サービスセンタＣＤ
        psw.setString(6, alarmInfoBO.getBillId().getValue());             // 警報情報・ビルＩＤを設定します。
        psw.setByteNull(7, alarmInfoBO.getBlrankCd().getValue());         // 警報情報・ビルランクＣＤを設定します。
        psw.setShortNull(8, alarmInfoBO.getFloorCd().getValue());         // 警報情報・設置フロアＣＤを設定します。
        psw.setString(9, alarmInfoBO.getFloorNm().getValue());            // 警報情報・設置フロア名称を設定します。
        psw.setString(10, alarmInfoBO.getXferId().getValue());            // 警報情報・情報転送装置ＩＤを設定します。
        psw.setString(11, alarmInfoBO.getSotiId().getValue());            // 警報情報・監視装置ＩＤを設定します。
        psw.setIntNull(12, alarmInfoBO.getKeihouCd().getValue());         // 警報情報・警報内容ＣＤを設定します。
        psw.setString(13, recvAlarmInfoBO.getEditKeihouNm());             // 警報情報・警報内容名称を設定します。
        psw.setShortNull(14, alarmInfoBO.getKeihouSbtCd().getValue());    // 警報情報・警報種別ＣＤを設定します。
        psw.setString(15, alarmInfoBO.getKeihouSbtNm().getValue());       // 警報情報・警報種別名称を設定します。
        psw.setShortNull(16, alarmInfoBO.getTikitansiSbtCd().getValue()); // 警報情報・地気端子識別ＣＤを設定します。
        psw.setByteNull(17, alarmInfoBO.getKeihodtSbt().getValue());      // 警報情報・警報日時識別を設定します。
        psw.setByteNull(18, alarmInfoBO.getKeihoSibtCd().getValue());     // 警報情報・警報識別ＣＤを設定します。
        psw.setByteNull(19, alarmInfoBO.getKeihoSistCd().getValue());     // 警報情報・警報識別詳細ＣＤを設定します。
        psw.setShortNull(20, alarmInfoBO.getTaioubunruiCd().getValue());  // 警報情報・対応分類ＣＤを設定します。
        psw.setString(21, alarmInfoBO.getTaioubunruiNm().getValue());     // 警報情報・対応分類名称を設定します。
        psw.setByteNull(22, alarmInfoBO.getMbFlg().getValue());           // 警報情報・Ｍ系・簡易ＲＥ識別フラグを設定します。
        psw.setByteNull(23, alarmInfoBO.getTidenMskFlg().getValue());     // 警報情報・停電マスクフラグを設定します。
        psw.setIntNull(24, recvAlarmInfoBO.getTidenMskcFlg());            // 警報情報・停電マスク中フラグを設定します。
        psw.setByteNull(25, alarmInfoBO.getKeihoMskFlg().getValue());     // 警報情報・警報マスクフラグを設定します。
        psw.setIntNull(26, recvAlarmInfoBO.getKeihoMskcFlg());            // 警報情報・警報マスク中フラグを設定します。
        psw.setIntNull(27, alarmInfoBO.getSinsetuFlg().getValue());       // 警報情報・新設中試験モードフラグを設定します。
        psw.setIntNull(28, recvAlarmInfoBO.getEnSikenFlg());              // 警報情報・遠隔試験中フラグを設定します。
        psw.setIntNull(29, recvAlarmInfoBO.getTushincFlg());              // 警報情報・通信異常マスク中フラグを設定します。
        psw.setIntNull(30, recvAlarmInfoBO.getHoudenFlg());               // 警報情報・放電マスク中フラグを設定します。
        psw.setIntNull(31, recvAlarmInfoBO.getKyoyuFlg());                // 警報情報・共有フラグを設定します。
        psw.setLongNull(32, recvAlarmInfoBO.getKeisokuGid());             // 警報情報・警報計測値グループＩＤを設定します。
        psw.setString(33, recvAlarmInfoBO.getRecUpdateId());              // 警報情報・レコード更新者を設定します。

        return ps;
    }

}

/*
 * $Log: UdgenAlarmEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
