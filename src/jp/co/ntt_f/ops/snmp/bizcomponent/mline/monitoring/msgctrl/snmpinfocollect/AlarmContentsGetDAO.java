package jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報内容取得クラスです。</p>
 * <p>[詳 細] 検索キー(監視装置ＩＤ:sotiId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0261 対応。
 *            2008/01/11 v3_2-16,35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2008/01/11 李 哲換 v3_2-16,35 変更
 */
public class AlarmContentsGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmContentsGetDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報内容取得";

    /**
     * ヒント句です。
     */
    //v3_2-35 修正開始
    //private static final String HINT = DBUtil.createSelHint(
    //        "USE_NL(E_CHIKI,E_KEIHOUSBT_A,E_KEIHOUSBT_B,E_KEIHOUSBT_C,E_TAIO_BUNRUI_A,"
    //        + "E_TAIO_BUNRUI_B,E_TAIO_BUNRUI_C,E_KEIHOU_NAIYO)"
    //        + " INDEX(E_CHIKI E_CHIKI_N2) INDEX(E_KEIHOUSBT_A E_KEIHOUSBT_P)"
    //        + " INDEX(E_KEIHOUSBT_B E_KEIHOUSBT_P) INDEX(E_KEIHOUSBT_C E_KEIHOUSBT_P)"
    //        + " INDEX(E_TAIO_BUNRUI_A E_TAIO_BUNRUI_P) INDEX(E_TAIO_BUNRUI_B E_TAIO_BUNRUI_P)"
    //        + " INDEX(E_TAIO_BUNRUI_C E_TAIO_BUNRUI_P) INDEX(E_KEIHOU_NAIYO E_KEIHOU_NAIYO_P)", "AlarmContentsGetDAO");
    private static final String HINT = DBUtil.createSelHint(
            "LEADING(E_CHIKI) "
            + "INDEX(E_CHIKI E_CHIKI_N2) "
            + "INDEX(E_KEIHOUSBT_A E_KEIHOUSBT_P) "
            + "INDEX(E_KEIHOUSBT_B E_KEIHOUSBT_P) "
            + "INDEX(E_KEIHOUSBT_C E_KEIHOUSBT_P) "
            + "INDEX(E_KEIHOU_NAIYO E_KEIHOU_NAIYO_P) "
            + "USE_NL(E_KEIHOUSBT_A,E_KEIHOUSBT_B,E_KEIHOUSBT_C,E_KEIHOU_NAIYO)", "AlarmContentsGetDAO");
    //v3_2-35 修正終了
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

    " SELECT " + HINT
    + "     E_CHIKI.A_SOTI_ID,"
    + "     E_CHIKI.A_CHIKI_ID,"
    + "     E_CHIKI.A_KEIHOU_CD,"
    + "     E_CHIKI.A_KEIHOUSBT_CD,"
    + "     E_CHIKI.A_TIKITANSISBT_CD,"
    //v3_2-35 削除行
    //+ "     E_CHIKI.A_TAIOUBUNRUI_CD,"
    + "     E_CHIKI.A_TIDENMSK_FLG,"
    + "     E_CHIKI.A_KEIHO_MSK_FLG,"
    + "     E_CHIKI.A_AUTO_DELIV_FLG,"
    //v3_2-16 削除行
    //+ "     E_CHIKI.A_AUTO_TAIO_FLG,"
    + "     E_CHIKI.A_TM1_FLG,"
    + "     E_CHIKI.A_TM1_VALUE,"
    + "     E_CHIKI.A_TM1_KHSBT_CD,"
    //v3_2-35 削除行
    //+ "     E_CHIKI.A_TM1_THBRI_CD,"
    + "     E_CHIKI.A_TM1_TMASK_FLG,"
    + "     E_CHIKI.A_TM1_MASK_FLG,"
    + "     E_CHIKI.A_TM1_DELIV_FLG,"
    //v3_2-16 削除行
    //+ "     E_CHIKI.A_TM1_TAIO_FLG,"
    + "     E_CHIKI.A_TM1_MACRO_FLG,"
    + "     E_CHIKI.A_TM2_FLG,"
    + "     E_CHIKI.A_TM2_VALUE,"
    + "     E_CHIKI.A_TM2_KHSBT_CD,"
    //v3_2-35 削除行
    //+ "     E_CHIKI.A_TM2_THBRI_CD,"
    + "     E_CHIKI.A_TM2_TMASK_FLG,"
    + "     E_CHIKI.A_TM2_MASK_FLG,"
    + "     E_CHIKI.A_TM2_DELIV_FLG,"
    //v3_2-16 削除行
    //+ "     E_CHIKI.A_TM2_TAIO_FLG,"
    + "     E_CHIKI.A_TM2_MACRO_FLG,"
    + "     E_CHIKI.A_MACRO_FLG,"
    + "     E_CHIKI.A_OID,"
    + "     E_CHIKI.A_MIB_TYPE,"
    + "     E_CHIKI.A_HASSEI_ID,"
    + "     E_CHIKI.A_HA_FU_KBN,"
    + "     E_KEIHOU_NAIYO.A_KEIHOU_NM,"
    //v3_2-35 削除開始
    //+ "     E_TAIO_BUNRUI_A.A_TAIOUBUNRUI_NM as A_TAIOUBUNRUI_NM_A,"
    //+ "     E_TAIO_BUNRUI_B.A_TAIOUBUNRUI_NM as A_TAIOUBUNRUI_NM_B,"
    //+ "     E_TAIO_BUNRUI_C.A_TAIOUBUNRUI_NM as A_TAIOUBUNRUI_NM_C,"
    //v3_2-35 削除終了
    + "     E_KEIHOUSBT_A.A_KEIHOUSBT_NM as A_KEIHOUSBT_NM_A,"
    + "     E_KEIHOUSBT_B.A_KEIHOUSBT_NM as A_KEIHOUSBT_NM_B,"
    + "     E_KEIHOUSBT_C.A_KEIHOUSBT_NM as A_KEIHOUSBT_NM_C"
    + " FROM"
    + "     E_CHIKI"
    + "     INNER JOIN E_KEIHOUSBT E_KEIHOUSBT_A ON"
    + "         (E_KEIHOUSBT_A.A_KEIHOUSBT_CD = E_CHIKI.A_KEIHOUSBT_CD)"
    + "     LEFT JOIN E_KEIHOUSBT E_KEIHOUSBT_B ON"
    + "         (E_KEIHOUSBT_B.A_KEIHOUSBT_CD = E_CHIKI.A_TM1_KHSBT_CD)"
    + "     LEFT JOIN E_KEIHOUSBT E_KEIHOUSBT_C ON"
    + "         (E_KEIHOUSBT_C.A_KEIHOUSBT_CD = E_CHIKI.A_TM2_KHSBT_CD)"
    + "     INNER JOIN E_KEIHOU_NAIYO ON"
    + "         (E_KEIHOU_NAIYO.A_KEIHOU_CD = E_CHIKI.A_KEIHOU_CD)"
    //v3_2-35 削除開始
    //+ "     LEFT JOIN E_TAIO_BUNRUI E_TAIO_BUNRUI_A ON"
    //+ "         (E_TAIO_BUNRUI_A.A_TAIOUBUNRUI_CD = E_CHIKI.A_TAIOUBUNRUI_CD)"
    //+ "     LEFT JOIN E_TAIO_BUNRUI E_TAIO_BUNRUI_B ON"
    //+ "         (E_TAIO_BUNRUI_B.A_TAIOUBUNRUI_CD = E_CHIKI.A_TM1_THBRI_CD)"
    //+ "     LEFT JOIN E_TAIO_BUNRUI E_TAIO_BUNRUI_C ON"
    //+ "         (E_TAIO_BUNRUI_C.A_TAIOUBUNRUI_CD = E_CHIKI.A_TM2_THBRI_CD)"
    //v3_2-35 削除終了
    + " WHERE"
    + "     E_CHIKI.A_SOTI_ID = ?"
    + " ORDER BY"
    + "     E_CHIKI.A_OID,E_CHIKI.A_HASSEI_ID";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public AlarmContentsGetDAO(String newUserId) {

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
        return SELECT_SQL;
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
    protected PreparedStatement setParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {

        AlarmContentsGetBO selectBO = (AlarmContentsGetBO)bo;

        ps.setString(1, selectBO.getSotiId().toString());

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ArrayList lst = new ArrayList();
        ResultSetWrap rsW =  new ResultSetWrap(rs);

        while (rsW.next()) {
            AlarmContentsGetBO row = new AlarmContentsGetBO();

            row.setSotiId(rsW.getString("A_SOTI_ID")); // 監視装置ID

            row.setChikiId(rsW.getString("A_CHIKI_ID")); // 地気ID
            row.setKeihouCd(rsW.getIntNull("A_KEIHOU_CD")); // 警報内容CD
            row.setKeihousbtCd(rsW.getShortNull("A_KEIHOUSBT_CD")); // 警報種別CD
            row.setTikitansisbtCd(rsW.getShortNull("A_TIKITANSISBT_CD")); // 地気端子種別CD
            //v3_2-35 削除行
            //row.setTaioubunruiCd(rsW.getShortNull("A_TAIOUBUNRUI_CD")); // 対応分類CD
            row.setTidenmskFlg(rsW.getByteNull("A_TIDENMSK_FLG")); // 停電マスクフラグ
            row.setKeihoMskFlg(rsW.getByteNull("A_KEIHO_MSK_FLG")); // 警報マスクフラグ
            row.setAutoDelivFlg(rsW.getByteNull("A_AUTO_DELIV_FLG")); // 自動配信対象フラグ
            //v3_2-16 削除行
            //row.setAutoTaioFlg(rsW.getByteNull("A_AUTO_TAIO_FLG")); // 自動対応管理フラグ
            row.setTm1Flg(rsW.getByteNull("A_TM1_FLG")); // 時間しきい値1対象フラグ
            row.setTm1Value(rsW.getIntNull("A_TM1_VALUE")); // 時間しきい値1設定値
            row.setTm1KhsbtCd(rsW.getShortNull("A_TM1_KHSBT_CD")); // 時間しきい値1警報種別CD
            //v3_2-35 削除行
            //row.setTm1ThbriCd(rsW.getShortNull("A_TM1_THBRI_CD")); // 時間しきい値1対応分類CD
            row.setTm1TmaskFlg(rsW.getByteNull("A_TM1_TMASK_FLG")); // 時間しきい値1停電マスクフラグ
            row.setTm1MaskFlg(rsW.getByteNull("A_TM1_MASK_FLG")); // 時間しきい値1作業警報マスクフラグ
            row.setTm1DelivFlg(rsW.getByteNull("A_TM1_DELIV_FLG")); // 時間しきい値1自動配信対象フラグ
            //v3_2-35 削除行
            //row.setTm1TaioFlg(rsW.getByteNull("A_TM1_TAIO_FLG")); // 時間しきい値1自動対応管理フラグ
            row.setTm1MacroFlg(rsW.getByteNull("A_TM1_MACRO_FLG")); // 時間しきい値1マクロ警報対象フラグ
            row.setTm2Flg(rsW.getByteNull("A_TM2_FLG")); // 時間しきい値2対象フラグ
            row.setTm2Value(rsW.getIntNull("A_TM2_VALUE")); // 時間しきい値2設定値
            row.setTm2KhsbtCd(rsW.getShortNull("A_TM2_KHSBT_CD")); // 時間しきい値2警報種別CD
            //v3_2-35 削除行
            //row.setTm2ThbriCd(rsW.getShortNull("A_TM2_THBRI_CD")); // 時間しきい値2対応分類CD
            row.setTm2TmaskFlg(rsW.getByteNull("A_TM2_TMASK_FLG")); // 時間しきい値2停電マスクフラグ
            row.setTm2MaskFlg(rsW.getByteNull("A_TM2_MASK_FLG")); // 時間しきい値2作業警報マスクフラグ
            row.setTm2DelivFlg(rsW.getByteNull("A_TM2_DELIV_FLG")); // 時間しきい値2自動配信対象フラグ
            //v3_2-16 削除行
            //row.setTm2TaioFlg(rsW.getByteNull("A_TM2_TAIO_FLG")); // 時間しきい値2自動対応管理フラグ
            row.setTm2MacroFlg(rsW.getByteNull("A_TM2_MACRO_FLG")); // 時間しきい値2マクロ警報対象フラグ
            row.setMacroFlg(rsW.getByteNull("A_MACRO_FLG")); // マクロ警報対象フラグ
            row.setOid(rsW.getString("A_OID")); // OID
            row.setMibType(rsW.getShortNull("A_MIB_TYPE")); // MIB種別
            row.setHasseiId(rsW.getString("A_HASSEI_ID")); // 発生ID
            row.setHaFuKbn(rsW.getByteNull("A_HA_FU_KBN")); // 発生/復旧区分
            row.setKeihouNm(rsW.getString("A_KEIHOU_NM")); // 警報内容名称
            //v3_2-35 削除開始
            //row.setTaioubunruiNmA(rsW.getString("A_TAIOUBUNRUI_NM_A")); // 対応分類名称 A
            //row.setTaioubunruiNmB(rsW.getString("A_TAIOUBUNRUI_NM_B")); // 対応分類名称 B
            //row.setTaioubunruiNmC(rsW.getString("A_TAIOUBUNRUI_NM_C")); // 対応分類名称 C
            //v3_2-35 削除終了
            row.setKeihousbtNmA(rsW.getString("A_KEIHOUSBT_NM_A")); // 警報種別名称 A
            row.setKeihousbtNmB(rsW.getString("A_KEIHOUSBT_NM_B")); // 警報種別名称 B
            row.setKeihousbtNmC(rsW.getString("A_KEIHOUSBT_NM_C")); // 警報種別名称 C
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: AlarmContentsGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
