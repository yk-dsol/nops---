package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.keihoupdate;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.DataSakbnCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.alarmreevaluation.DataReflectEventBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報、警報履歴（発生）取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中谷 崇浩
 */
public final class KeihorSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報、警報履歴（発生）取得機能";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "KeihorSelectDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL1 =
          "SELECT " + HINT + " "
        +     "KHO.A_KEIHO_ID KHOA_KEIHO_ID, "
        +     "KHO.A_HOUDEN_FLG KHOA_HOUDEN_FLG, "
        +     "KHO.A_ENSIKEN_FLG KHOA_ENSIKEN_FLG, "
        +     "KHO.A_TIDENMSKC_FLG KHOA_TIDENMSKC_FLG, "
        +     "KHO.A_KEIHO_MSKC_FLG KHOA_KEIHO_MSKC_FLG, "
        +     "KHO.A_TUSHINC_FLG KHOA_TUSHINC_FLG, "
        +     "KHO.A_BLRANK_CD KHOA_BLRANK_CD, "
        +     "KHO.A_FLOOR_CD KHOA_FLOOR_CD, "
        +     "KHO.A_FLOOR_NM KHOA_FLOOR_NM, "
        +     "KHO.A_TAIOUBUNRUI_CD KHOA_TAIOUBUNRUI_CD, "
        +     "KHO.A_TAIOUBUNRUI_NM KHOA_TAIOUBUNRUI_NM, "
        +     "KHO.A_XFER_ID KHOA_XFER_ID,"
        +     "KHO.A_MB_FLG KHOA_MB_FLG,"
        +     "A_KEIHO_ID_SEQ.NEXTVAL VAL,"
        +     "KHOR.A_KEIHO_ID, "
        +     "KHOR.A_HE_HU_FLG, "
        +     "KHOR.A_KHAFU_DT, "
        +     "KHOR.A_SITEN_CD, "
        +     "KHOR.A_SITEN_RID, "
        +     "KHOR.A_EIGYO_CD, "
        +     "KHOR.A_EIGYO_RID, "
        +     "KHOR.A_SC_CD, "
        +     "KHOR.A_SC_RID, "
        +     "KHOR.A_BILL_ID, "
        +     "KHOR.A_BILL_RID, "
        +     "KHOR.A_BLRANK_CD, "
        +     "KHOR.A_FLOOR_CD, "
        +     "KHOR.A_FLOOR_NM, "
        +     "KHOR.A_SOTI_ID, "
        +     "KHOR.A_KSOUCHI_RID, "
        +     "KHOR.A_SISNKAI_BK_RID, "
        +     "KHOR.A_SISNKAI_SO_CD, "
        +     "KHOR.A_SISNKAI_SO_RID, "
        +     "KHOR.A_SISNJGHB_CD, "
        +     "KHOR.A_SISNJGBU_CD, "
        +     "KHOR.A_SISNJGSH_CD, "
        +     "KHOR.A_SISNJGSH_RID, "
        +     "KHOR.A_MB_FLG, "
        +     "KHOR.A_KEIHOU_CD, "
        +     "KHOR.A_KEIHOU_NM, "
        +     "KHOR.A_KEIHOUSBT_CD, "
        +     "KHOR.A_KEIHOUSBT_NM, "
        +     "KHOR.A_TIKITANSISBT_CD, "
        +     "KHOR.A_KEIHODT_SBT, "
        +     "KHOR.A_KEIHO_SIBT_CD, "
        +     "KHOR.A_KEIHO_SIST_CD, "
        +     "KHOR.A_TAIOUBUNRUI_CD, "
        +     "KHOR.A_TAIOUBUNRUI_NM, "
        +     "KHOR.A_TIDENMSK_FLG, "
        +     "KHOR.A_TIDENMATI_FLG, "
        +     "KHOR.A_TIDENMSKC_FLG, "
        +     "KHOR.A_KEIHO_MSK_FLG, "
        +     "KHOR.A_KEIHO_MSKC_FLG, "
        +     "KHOR.A_BKEI_FLG, "
        +     "KHOR.A_SINSETU_FLG, "
        +     "KHOR.A_RESIKEN_FLG, "
        +     "KHOR.A_SIKEN_FLG, "
        +     "KHOR.A_ENSIKEN_FLG, "
        +     "KHOR.A_TUSHINC_FLG, "
        +     "KHOR.A_HOUDENMATI_FLG, "
        +     "KHOR.A_HOUDEN_FLG, "
        +     "KHOR.A_TAIOCYU_FLG, "
        +     "KHOR.A_YOKUKAISBT_CD, "
        +     "KHOR.A_YOKUKAI_MDT, "
        +     "KHOR.A_UNIT_SU, "
        +     "KHOR.A_KYOYU_FLG, "
        +     "KHOR.A_MIKAKU_FLG, "
        +     "KHOR.A_GEN_ID, "
        +     "KHOR.A_RECV_ID, "
        +     "KHOR.A_SHINDAN_G, "
        +     "KHOR.A_KEISOKU_GID, "
        +     "KHOR.A_REC_TIMESTAMP, "
        +     "KHOR.A_REC_UPDATE_ID "
        + "FROM "
        +     "E_KEIHO KHO, "
        +     "E_KEIHOR KHOR "
        + "WHERE "
        +     "KHO.A_SOTI_ID       = ? "
        + "AND KHO.A_KEIHOUSBT_CD  = ? "
        + "AND KHO.A_KEIHOU_CD     = ? "
        + "AND KHO.A_KEIHO_SIBT_CD = ? "
        + "AND KHO.A_KEIHO_SIST_CD = ? "
        + "AND KHO.A_KEIHO_ID      = KHOR.A_KEIHO_ID ";

    /**
     * 検索用の SQL 文（監視装置の追加・削除）です。
     */
    private static final String SELECT_SQL2 =
        "AND KHO.A_XFER_ID = ? ";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public KeihorSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        DataReflectEventBO reqBo = (DataReflectEventBO)bo;

        StringBuffer str = new StringBuffer();
        str.append(SELECT_SQL1);

        // データ反映区分CDが「監視装置の削除」の場合
        if (reqBo.getDataSakbnCd() == DataSakbnCdConstants.DEL_MONITOREQUIP) {
            str.append(SELECT_SQL2);
        }

        return str.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        DataReflectEventBO reqBo = (DataReflectEventBO)bo;

        int index = 0;
        ps.setString(++index, reqBo.getSotiId());
        ps.setInt   (++index, reqBo.getKeihousbtCd());
        ps.setInt   (++index, reqBo.getKeihouCd());
        ps.setInt   (++index, reqBo.getKeihoSibtCd());
        ps.setInt   (++index, reqBo.getKeihoSistCd());

        // データ反映区分CDが「監視装置の削除」の場合
        if (reqBo.getDataSakbnCd() == DataSakbnCdConstants.DEL_MONITOREQUIP) {
            ps.setString(++index, reqBo.getDataSatblId());
        }

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ResultSetWrap rsw = new ResultSetWrap(rs);

        List list = new ArrayList();
        while (rsw.next()) {
            // 検索結果を取得しリストに追加
            KeihorBO tmp = new KeihorBO();
            tmp.setKeihoKeihoId(rsw.getLongNull("KHOA_KEIHO_ID"));
            tmp.setKeihorKeihoId(rsw.getLongNull("A_KEIHO_ID"));
            tmp.setFukkyuKeihoId(rsw.getLongNull("VAL"));
            tmp.setHeHuFlg(rsw.getIntNull("A_HE_HU_FLG"));
            tmp.setKhafuDt(rsw.getTimestamp("A_KHAFU_DT"));
            tmp.setSitenCd(rsw.getIntNull("A_SITEN_CD"));
            tmp.setSitenRid(rsw.getLongNull("A_SITEN_RID"));
            tmp.setEigyoCd(rsw.getIntNull("A_EIGYO_CD"));
            tmp.setEigyoRid(rsw.getLongNull("A_EIGYO_RID"));
            tmp.setScCd(rsw.getIntNull("A_SC_CD"));
            tmp.setScRid(rsw.getLongNull("A_SC_RID"));
            tmp.setBillId(rsw.getString("A_BILL_ID"));
            tmp.setBillRid(rsw.getLongNull("A_BILL_RID"));
            tmp.setBlrankCd(rsw.getIntNull("A_BLRANK_CD"));
            tmp.setFloorCd(rsw.getIntNull("A_FLOOR_CD"));
            tmp.setFloorNm(rsw.getString("A_FLOOR_NM"));
            tmp.setSotiId(rsw.getString("A_SOTI_ID"));
            tmp.setKsouchiRid(rsw.getLongNull("A_KSOUCHI_RID"));
            tmp.setSisnkaiBkRid(rsw.getLongNull("A_SISNKAI_BK_RID"));
            tmp.setSisnkaiSoCd(rsw.getIntNull("A_SISNKAI_SO_CD"));
            tmp.setSisnkaiSoRid(rsw.getLongNull("A_SISNKAI_SO_RID"));
            tmp.setSisnjghbCd(rsw.getIntNull("A_SISNJGHB_CD"));
            tmp.setSisnjgbuCd(rsw.getIntNull("A_SISNJGBU_CD"));
            tmp.setSisnjgshCd(rsw.getIntNull("A_SISNJGSH_CD"));
            tmp.setSisnjgshRid(rsw.getLongNull("A_SISNJGSH_RID"));
            tmp.setMbFlg(rsw.getIntNull("A_MB_FLG"));
            tmp.setKeihouCd(rsw.getIntNull("A_KEIHOU_CD"));
            tmp.setKeihouNm(rsw.getString("A_KEIHOU_NM"));
            tmp.setKeihousbtCd(rsw.getIntNull("A_KEIHOUSBT_CD"));
            tmp.setKeihousbtNm(rsw.getString("A_KEIHOUSBT_NM"));
            tmp.setTikitansisbtCd(rsw.getIntNull("A_TIKITANSISBT_CD"));
            tmp.setKeihodtSbt(rsw.getIntNull("A_KEIHODT_SBT"));
            tmp.setKeihoSibtCd(rsw.getIntNull("A_KEIHO_SIBT_CD"));
            tmp.setKeihoSistCd(rsw.getIntNull("A_KEIHO_SIST_CD"));
            tmp.setTaioubunruiCd(rsw.getIntNull("A_TAIOUBUNRUI_CD"));
            tmp.setTaioubunruiNm(rsw.getString("A_TAIOUBUNRUI_NM"));
            tmp.setTidenmskFlg(rsw.getIntNull("A_TIDENMSK_FLG"));
            tmp.setTidenmatiFlg(rsw.getIntNull("A_TIDENMATI_FLG"));
            tmp.setTidenmskcFlg(rsw.getIntNull("A_TIDENMSKC_FLG"));
            tmp.setKeihoMskFlg(rsw.getIntNull("A_KEIHO_MSK_FLG"));
            tmp.setKeihoMskcFlg(rsw.getIntNull("A_KEIHO_MSKC_FLG"));
            tmp.setBkeiFlg(rsw.getIntNull("A_BKEI_FLG"));
            tmp.setSinsetuFlg(rsw.getIntNull("A_SINSETU_FLG"));
            tmp.setResikenFlg(rsw.getIntNull("A_RESIKEN_FLG"));
            tmp.setSikenFlg(rsw.getIntNull("A_SIKEN_FLG"));
            tmp.setEnsikenFlg(rsw.getIntNull("A_ENSIKEN_FLG"));
            tmp.setTushincFlg(rsw.getIntNull("A_TUSHINC_FLG"));
            tmp.setHoudenmatiFlg(rsw.getIntNull("A_HOUDENMATI_FLG"));
            tmp.setHoudenFlg(rsw.getIntNull("A_HOUDEN_FLG"));
            tmp.setTaiocyuFlg(rsw.getIntNull("A_TAIOCYU_FLG"));
            tmp.setYokukaisbtCd(rsw.getIntNull("A_YOKUKAISBT_CD"));
            tmp.setYokukaiMdt(rsw.getTimestamp("A_YOKUKAI_MDT"));
            tmp.setUnitSu(rsw.getIntNull("A_UNIT_SU"));
            tmp.setKyoyuFlg(rsw.getIntNull("A_KYOYU_FLG"));
            tmp.setMikakuFlg(rsw.getIntNull("A_MIKAKU_FLG"));
            tmp.setGenId(rsw.getLongNull("A_GEN_ID"));
            tmp.setRecvId(rsw.getLongNull("A_RECV_ID"));
            tmp.setShindanG(rsw.getString("A_SHINDAN_G"));
            tmp.setKeisokuGid(rsw.getLongNull("A_KEISOKU_GID"));
            tmp.setRecTimestamp(rsw.getTimestamp("A_REC_TIMESTAMP"));
            tmp.setRecUpdateId(rsw.getString("A_REC_UPDATE_ID"));
            tmp.setKeihoHoudenFlg(rsw.getIntNull("KHOA_HOUDEN_FLG"));
            tmp.setKeihoEnsikenFlg(rsw.getIntNull("KHOA_ENSIKEN_FLG"));
            tmp.setKeihoTidenmskcFlg(rsw.getIntNull("KHOA_TIDENMSKC_FLG"));
            tmp.setKeihoKeihoMskcFlg(rsw.getIntNull("KHOA_KEIHO_MSKC_FLG"));
            tmp.setKeihoTushincFlg(rsw.getIntNull("KHOA_TUSHINC_FLG"));
            tmp.setKeihoBlrankCd(rsw.getIntNull("KHOA_BLRANK_CD"));
            tmp.setKeihoFloorCd(rsw.getIntNull("KHOA_FLOOR_CD"));
            tmp.setKeihoFloorNm(rsw.getString("KHOA_FLOOR_NM"));
            tmp.setKeihoTaioubunruiCd(rsw.getIntNull("KHOA_TAIOUBUNRUI_CD"));
            tmp.setKeihoTaioubunruiNm(rsw.getString("KHOA_TAIOUBUNRUI_NM"));
            tmp.setKeihoXferId(rsw.getString("KHOA_XFER_ID"));
            tmp.setKeihoMbFlg(rsw.getIntNull("KHOA_MB_FLG"));

            list.add(tmp);
        }
        return list;
    }
}

/*
 * $Log: KeihorSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
