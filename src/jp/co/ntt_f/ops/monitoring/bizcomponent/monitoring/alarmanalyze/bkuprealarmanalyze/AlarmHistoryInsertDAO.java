package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprealarmanalyze;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報履歴Ｅに警報情報を登録するクラスです。</p>
 * <p>[詳 細] 編集用警報情報電文の項目を登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class AlarmHistoryInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmHistoryInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴Ｅ登録クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "AlarmHistoryInsertDAO");

    /**
     * 警報履歴Ｅ登録ＳＱＬ文です。
     */
    private static final String INSERT_SQL =
        "INSERT" + HINT
        + " INTO"
        + " E_KEIHOR"
        + " ("
        + " A_KEIHO_ID,"
        + " A_HE_HU_FLG,"
        + " A_KHAFU_DT,"
        + " A_SITEN_CD,"
        + " A_SITEN_RID,"
        + " A_EIGYO_CD,"
        + " A_EIGYO_RID,"
        + " A_SC_CD,"
        + " A_SC_RID,"
        + " A_BILL_ID,"
        + " A_BILL_RID,"
        + " A_BLRANK_CD,"
        + " A_FLOOR_CD,"
        + " A_FLOOR_NM,"
        + " A_SOTI_ID,"
        + " A_KSOUCHI_RID,"
        + " A_SISNKAI_BK_RID,"
        + " A_SISNKAI_SO_CD,"
        + " A_SISNKAI_SO_RID,"
        + " A_SISNJGHB_CD,"
        + " A_SISNJGBU_CD,"
        + " A_SISNJGSH_CD,"
        + " A_SISNJGSH_RID,"
        + " A_MB_FLG,"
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
        + " A_TIDENMSK_FLG,"
        + " A_TIDENMATI_FLG,"
        + " A_TIDENMSKC_FLG,"
        + " A_KEIHO_MSK_FLG,"
        + " A_KEIHO_MSKC_FLG,"
        + " A_BKEI_FLG,"
        + " A_SINSETU_FLG,"
        + " A_RESIKEN_FLG,"
        + " A_SIKEN_FLG,"
        + " A_ENSIKEN_FLG,"
        + " A_TUSHINC_FLG,"
        + " A_HOUDENMATI_FLG,"
        + " A_HOUDEN_FLG,"
        + " A_TAIOCYU_FLG,"
        + " A_YOKUKAISBT_CD,"
        + " A_YOKUKAI_MDT,"
        + " A_UNIT_SU,"
        + " A_KYOYU_FLG,"
        + " A_MIKAKU_FLG,"
        + " A_GEN_ID,"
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
    public AlarmHistoryInsertDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public AlarmHistoryInsertDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 警報履歴Ｅに登録するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo 警報登録ビジネスオブジェクト
     * @return 警報履歴Ｅ登録ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        return INSERT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] 編集用警報情報電文の項目を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo)
        throws SQLException {

        final int paramKeihoId = 1;
        final int paramHehuFlg = 2;
        final int paramKhatuDt = 3;
        final int paramSitenCd = 4;
        final int paramSitenRid = 5;
        final int paramEigyoCd = 6;
        final int paramEigyoRid = 7;
        final int paramScCd = 8;
        final int paramScRid = 9;
        final int paramBilId = 10;
        final int paramBilRid = 11;
        final int paramBlrankCd = 12;
        final int paramFloorCd = 13;
        final int paramFloorNm = 14;
        final int paramSotiId = 15;
        final int paramKsouchiRid = 16;
        final int paramSisnkaiBkRid = 17;
        final int paramSisnkaiSoCd = 18;
        final int paramSisnkaiSoRid = 19;
        final int paramSisnjghbCd = 20;
        final int paramSisnjgbuCd = 21;
        final int paramSisnjgshCd = 22;
        final int paramSisnjgshRid = 23;
        final int paramMbFlg = 24;
        final int paramKeihouCd = 25;
        final int paramKeihouNm = 26;
        final int paramKeihouSbtCd = 27;
        final int paramKeihouSbtNm = 28;
        final int paramTikitansiSbtCd = 29;
        final int paramKeihoDtSbt = 30;
        final int paramKeihoSibtCd = 31;
        final int paramKeihoSistCd = 32;
        final int paramTaioubunruiCd = 33;
        final int paramTaioubunruiNm = 34;
        final int paramTidenMskFlg = 35;
        final int paramTidenmatiFlg = 36;
        final int paramTidenMskcFlg = 37;
        final int paramKeihoMskFlg = 38;
        final int paramKeihoMskcFlg = 39;
        final int paramBkeiFlg = 40;
        final int paramSinsetuFlg = 41;
        final int paramResikenFlg = 42;
        final int paramSikenFlg = 43;
        final int paramEnsikenFlg = 44;
        final int paramTushincFlg = 45;
        final int paramHoudenmatiFlg = 46;
        final int paramHoudenFlg = 47;
        final int paramTaiocyuFlg = 48;
        final int paramYokukaiSbtCd = 49;
        final int paramYokukaiMdt = 50;
        final int paramUnitSu = 51;
        final int paramKyoyuFlg = 52;
        final int paramMikakuFlg = 53;
        final int paramGenId = 54;
        final int paramKeisokuGid = 55;

        PreparedStatementWrap wrap = new PreparedStatementWrap(newPs);

        AlarmEntryBO entryBO = (AlarmEntryBO) newBo;
        wrap.setLongNull(paramKeihoId, entryBO.getKeihoId());
        wrap.setIntNull(paramHehuFlg, entryBO.getHanteiHehuFlg());
        wrap.setTimestamp(paramKhatuDt, entryBO.getKhatuDt());
        wrap.setShortNull(paramSitenCd, entryBO.getSitenCd());
        wrap.setLongNull(paramSitenRid, entryBO.getSitenRid());
        wrap.setShortNull(paramEigyoCd, entryBO.getEigyoCd());
        wrap.setLongNull(paramEigyoRid, entryBO.getEigyoRid());
        wrap.setShortNull(paramScCd, entryBO.getScCd());
        wrap.setLongNull(paramScRid, entryBO.getScRid());
        wrap.setString(paramBilId, entryBO.getBilId());
        wrap.setLongNull(paramBilRid, entryBO.getBilRid());
        wrap.setByteNull(paramBlrankCd, entryBO.getBlrankCd());
        wrap.setShortNull(paramFloorCd, entryBO.getFloorCd());
        wrap.setString(paramFloorNm, entryBO.getFloorNm());
        wrap.setString(paramSotiId, entryBO.getSotiId());
        wrap.setLongNull(paramKsouchiRid, entryBO.getKsouchiRid());
        wrap.setLongNull(paramSisnkaiBkRid, entryBO.getSisnkaiBkRid());
        wrap.setShortNull(paramSisnkaiSoCd, entryBO.getSisnkaiSoCd());
        wrap.setLongNull(paramSisnkaiSoRid, entryBO.getSisnkaiSoRid());
        wrap.setShortNull(paramSisnjghbCd, entryBO.getSisnjghbCd());
        wrap.setShortNull(paramSisnjgbuCd, entryBO.getSisnjgbuCd());
        wrap.setIntNull(paramSisnjgshCd, entryBO.getSisnjgshCd());
        wrap.setLongNull(paramSisnjgshRid, entryBO.getSisnjgshRid());
        wrap.setByteNull(paramMbFlg, entryBO.getMbFlg());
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
        wrap.setByteNull(paramTidenMskFlg, entryBO.getTidenMskFlg());
        wrap.setIntNull(paramTidenmatiFlg, entryBO.getTidenmatiFlg());
        wrap.setIntNull(paramTidenMskcFlg, entryBO.getTidenMskcFlg());
        wrap.setByteNull(paramKeihoMskFlg, entryBO.getKeihoMskFlg());
        wrap.setIntNull(paramKeihoMskcFlg, entryBO.getKeihoMskcFlg());
        wrap.setIntNull(paramBkeiFlg, entryBO.getBkeiFlg());
        wrap.setByteNull(paramSinsetuFlg, entryBO.getSinsetuFlg());
        wrap.setIntNull(paramResikenFlg, entryBO.getResikenFlg());
        wrap.setIntNull(paramSikenFlg, entryBO.getSikenFlg());
        wrap.setIntNull(paramEnsikenFlg, entryBO.getEnsikenFlg());
        wrap.setIntNull(paramTushincFlg, entryBO.getTushincFlg());
        wrap.setIntNull(paramHoudenmatiFlg, entryBO.getHoudenmatiFlg());
        wrap.setIntNull(paramHoudenFlg, entryBO.getHoudenFlg());
        wrap.setIntNull(paramTaiocyuFlg, entryBO.getTaiotyuFlg());
        wrap.setIntNull(paramYokukaiSbtCd, entryBO.getYokukaiSbt());
        wrap.setTimestamp(paramYokukaiMdt, entryBO.getYokukaiMdt());
        wrap.setShortNull(paramUnitSu, entryBO.getUnitSu());
        wrap.setIntNull(paramKyoyuFlg, entryBO.getKyoyuFlg());
        wrap.setIntNull(paramMikakuFlg, entryBO.getMikakuFlg());
        wrap.setLongNull(paramGenId, entryBO.getGenId());
        wrap.setLongNull(paramKeisokuGid, entryBO.getKeisokuGid());

        return newPs;
    }

}

/*
 * $Log: AlarmHistoryInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */