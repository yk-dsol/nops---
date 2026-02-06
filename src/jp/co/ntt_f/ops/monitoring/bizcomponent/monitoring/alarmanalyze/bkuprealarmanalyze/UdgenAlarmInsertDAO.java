package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprealarmanalyze;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報Ｅに警報情報を登録するクラスです。</p>
 * <p>[詳 細] 警報情報電文の項目を登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class UdgenAlarmInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報Ｅ登録クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "UdgenAlarmInsertDAO");

    /**
     * 発生中警報Ｅ登録ＳＱＬ文です。
     */
    private static final String INSERT_SQL =
        "INSERT" + HINT
        + " INTO"
        + " E_KEIHO"
        + " ("
        + " A_KEIHO_ID,"
        + " A_KHATU_DT,"
        + " A_SITEN_CD,"
        + " A_EIGYO_CD,"
        + " A_SC_CD,"
        + " A_BILL_ID,"
        + " A_BLRANK_CD,"
        + " A_FLOOR_CD,"
        + " A_FLOOR_NM,"
        + " A_XFER_ID,"
        + " A_SOTI_ID,"
        + " A_KEIHOU_CD,"
        + " A_KEIHOU_NM,"
        + " A_KEIHOUSBT_CD,"
        + " A_KEIHOUSBT_NM,"
        + " A_TIKITANSISBT_CD,"
        + " A_KEIHODT_SBT,"
        + " A_KEIHO_SIBT_CD,"
        + " A_KEIHO_SIST_CD,"
        + " A_TAIOUBUNRUI_CD,"
        + " A_TAIOUBUNRUI_NM,"
        + " A_MB_FLG,"
        + " A_TIDENMSK_FLG,"
        + " A_TIDENMSKC_FLG,"
        + " A_KEIHO_MSK_FLG,"
        + " A_KEIHO_MSKC_FLG,"
        + " A_SINSETU_FLG,"
        + " A_ENSIKEN_FLG,"
        + " A_TUSHINC_FLG,"
        + " A_HOUDEN_FLG,"
        + " A_KYOYU_FLG,"
        + " A_KEISOKU_GID,"
        + " A_REC_TIMESTAMP,"
        + " A_REC_UPDATE_ID"
        + " )"
        + " VALUES"
        + " ("
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " ?,"
        + " SYSDATE,"
        + "'" + FunctionConstants.BKUP_RE_ALARM_ANALYZE_ID + "'"
        + " )";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UdgenAlarmInsertDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public UdgenAlarmInsertDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 発生中警報Ｅに登録するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo 警報登録ビジネスオブジェクト
     * @return 発生中警報Ｅ登録ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        return INSERT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] 警報情報電文の項目を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo)
        throws SQLException {

        final int paramKeihoId = 1;
        final int paramKhatuDt = 2;
        final int paramSitenCd = 3;
        final int paramEigyoCd = 4;
        final int paramScCd = 5;
        final int paramBilId = 6;
        final int paramBlrankCd = 7;
        final int paramFloorCd = 8;
        final int paramFloorNm = 9;
        final int paramXferId = 10;
        final int paramSotiId = 11;
        final int paramKeihouCd = 12;
        final int paramKeihouNm = 13;
        final int paramKeihouSbtCd = 14;
        final int paramKeihouSbtNm = 15;
        final int paramTikitansiSbtCd = 16;
        final int paramKeihoDtSbt = 17;
        final int paramKeihoSibtCd = 18;
        final int paramKeihoSistCd = 19;
        final int paramTaioubunruiCd = 20;
        final int paramTaioubunruiNm = 21;
        final int paramMbFlg = 22;
        final int paramTidenMskFlg = 23;
        final int paramTidenMskcFlg = 24;
        final int paramKeihoMskFlg = 25;
        final int paramKeihoMskcFlg = 26;
        final int paramSinsetuFlg = 27;
        final int paramEnsikenFlg = 28;
        final int paramTushincFlg = 29;
        final int paramHoudenFlg = 30;
        final int paramKyoyuFlg = 31;
        final int paramKeisokuGid = 32;

        PreparedStatementWrap wrap = new PreparedStatementWrap(newPs);

        AlarmEntryBO entryBO = (AlarmEntryBO) newBo;
        wrap.setLongNull(paramKeihoId, entryBO.getKeihoId());
        wrap.setTimestamp(paramKhatuDt, entryBO.getKhatuDt());
        wrap.setShortNull(paramSitenCd, entryBO.getSitenCd());
        wrap.setShortNull(paramEigyoCd, entryBO.getEigyoCd());
        wrap.setShortNull(paramScCd, entryBO.getScCd());
        wrap.setString(paramBilId, entryBO.getBilId());
        wrap.setByteNull(paramBlrankCd, entryBO.getBlrankCd());
        wrap.setShortNull(paramFloorCd, entryBO.getFloorCd());
        wrap.setString(paramFloorNm, entryBO.getFloorNm());
        wrap.setString(paramXferId, entryBO.getXferId());
        wrap.setString(paramSotiId, entryBO.getSotiId());
        wrap.setIntNull(paramKeihouCd, entryBO.getKeihouCd());
        wrap.setString(paramKeihouNm, entryBO.getKeihouNm());
        wrap.setShortNull(paramKeihouSbtCd, entryBO.getKeihouSbtCd());
        wrap.setString(paramKeihouSbtNm, entryBO.getKeihouSbtNm());
        wrap.setShortNull(paramTikitansiSbtCd, entryBO.getTikitansiSbtCd());
        wrap.setByteNull(paramKeihoDtSbt, entryBO.getKeihoDtSbt());
        wrap.setByteNull(paramKeihoSibtCd, entryBO.getKeihoSibtCd());
        wrap.setByteNull(paramKeihoSistCd, entryBO.getKeihoSistCd());
        wrap.setShortNull(paramTaioubunruiCd, entryBO.getTaioubunruiCd());
        wrap.setString(paramTaioubunruiNm, entryBO.getTaioubunruiNm());
        wrap.setByteNull(paramMbFlg, entryBO.getMbFlg());
        wrap.setByteNull(paramTidenMskFlg, entryBO.getTidenMskFlg());
        wrap.setIntNull(paramTidenMskcFlg, entryBO.getTidenMskcFlg());
        wrap.setByteNull(paramKeihoMskFlg, entryBO.getKeihoMskFlg());
        wrap.setIntNull(paramKeihoMskcFlg, entryBO.getKeihoMskcFlg());
        wrap.setByteNull(paramSinsetuFlg, entryBO.getSinsetuFlg());
        wrap.setIntNull(paramEnsikenFlg, entryBO.getEnsikenFlg());
        wrap.setIntNull(paramTushincFlg, entryBO.getTushincFlg());
        wrap.setIntNull(paramHoudenFlg, entryBO.getHoudenFlg());
        wrap.setIntNull(paramKyoyuFlg, entryBO.getKyoyuFlg());
        wrap.setLongNull(paramKeisokuGid, entryBO.getKeisokuGid());

        return null;
    }

}

/*
 * $Log: UdgenAlarmInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */