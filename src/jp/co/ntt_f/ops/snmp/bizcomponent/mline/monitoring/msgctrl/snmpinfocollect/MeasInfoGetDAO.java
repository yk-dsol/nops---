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
 * <p>[概 要] 計測情報取得クラスです。</p>
 * <p>[詳 細] 検索キー(監視装置ＩＤ:sotiId)です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/11 v3_2-16,35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2008/01/11 李 哲換 v3_2-16,35 変更
 */
public class MeasInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測情報取得";

    /**
     * ヒント句です。
     */
    //v3_2-35 修正開始
    //private static final String HINT = DBUtil.createSelHint("", "MeasInfoGetDAO");
    private static final String HINT = DBUtil.createSelHint(
            "LEADING(E_KEISOKU) "
            + "INDEX(E_KEISOKU E_KEISOKU_N3) "
            + "INDEX(E_KEISOKUNAIYO E_KEISOKUNAIYO_P) "
            + "INDEX(E_KEISOKU_TANI E_KEISOKU_TANI_P) "
            + "INDEX(E_KEIHOUSBT_A E_KEIHOUSBT_P) "
            + "INDEX(E_KEIHOUSBT_B E_KEIHOUSBT_P) "
            + "INDEX(E_KEIHOUSBT_C E_KEIHOUSBT_P) "
            + "INDEX(E_KEIHOUSBT_D E_KEIHOUSBT_P) "
            + "USE_NL(E_KEISOKUNAIYO E_KEISOKU_TANI E_KEIHOUSBT_A E_KEIHOUSBT_B "
            + "E_KEIHOUSBT_C E_KEIHOUSBT_D)", "MeasInfoGetDAO");
    //v3_2-35 修正終了
    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL =

    " SELECT " + HINT
    + "     E_KEISOKU.A_SOTI_ID,"
    + "     E_KEISOKU.A_OID,"
    + "     E_KEISOKU.A_KEISOKU_ID,"
    + "     E_KEISOKU.A_KEISOKU_CD,"
    + "     E_KEISOKU.A_KEISOKUTANSISBT_CD,"
    + "     E_KEISOKU.A_KEISOKUTANI_CD,"
    + "     E_KEISOKU.A_BAIRITU,"
    + "     E_KEISOKU.A_KN_UP_FLG,"
    + "     E_KEISOKU.A_KN_UP_VALUE,"
    + "     E_KEISOKU.A_KN_UP_KHSBT_CD,"
    //v3_2-35 削除行
    //+ "     E_KEISOKU.A_KN_UP_THBRI_CD,"
    + "     E_KEISOKU.A_KN_UP_TMASK_FLG,"
    + "     E_KEISOKU.A_KN_UP_MASK_FLG,"
    + "     E_KEISOKU.A_KN_UP_DELIV_FLG,"
    //v3_2-16 削除行
    //+ "     E_KEISOKU.A_KN_UP_TAIO_FLG,"
    + "     E_KEISOKU.A_KN_UP_MACRO_FLG,"
    + "     E_KEISOKU.A_KN_DN_FLG,"
    + "     E_KEISOKU.A_KN_DN_VALUE,"
    + "     E_KEISOKU.A_KN_DN_KHSBT_CD,"
    //v3_2-35 削除行
    //+ "     E_KEISOKU.A_KN_DN_THBRI_CD,"
    + "     E_KEISOKU.A_KN_DN_TMASK_FLG,"
    + "     E_KEISOKU.A_KN_DN_MASK_FLG,"
    + "     E_KEISOKU.A_KN_DN_DELIV_FLG,"
    //v3_2-16 削除行
    //+ "     E_KEISOKU.A_KN_DN_TAIO_FLG,"
    + "     E_KEISOKU.A_KN_DN_MACRO_FLG,"
    + "     E_KEISOKU.A_HZ_UP_FLG,"
    + "     E_KEISOKU.A_HZ_UP_VALUE,"
    + "     E_KEISOKU.A_HZ_UP_KHSBT_CD,"
    //v3_2-35 削除行
    //+ "     E_KEISOKU.A_HZ_UP_THBRI_CD,"
    + "     E_KEISOKU.A_HZ_UP_TMASK_FLG,"
    + "     E_KEISOKU.A_HZ_UP_MASK_FLG,"
    + "     E_KEISOKU.A_HZ_UP_DELIV_FLG,"
    //v3_2-16 削除行
    //+ "     E_KEISOKU.A_HZ_UP_TAIO_FLG,"
    + "     E_KEISOKU.A_HZ_UP_MACRO_FLG,"
    + "     E_KEISOKU.A_HZ_DN_FLG,"
    + "     E_KEISOKU.A_HZ_DN_VALUE,"
    + "     E_KEISOKU.A_HZ_DN_KHSBT_CD,"
    //v3_2-35 削除行
    //+ "     E_KEISOKU.A_HZ_DN_THBRI_CD,"
    + "     E_KEISOKU.A_HZ_DN_TMASK_FLG,"
    + "     E_KEISOKU.A_HZ_DN_MASK_FLG,"
    + "     E_KEISOKU.A_HZ_DN_DELIV_FLG,"
    //v3_2-16 削除行
    //+ "     E_KEISOKU.A_HZ_DN_TAIO_FLG,"
    + "     E_KEISOKU.A_HZ_DN_MACRO_FLG,"
    + "     E_KEISOKUNAIYO.A_KEISOKU_NM,"
    + "     E_KEISOKU_TANI.A_KEISOKUTANI_NM,"
    + "     E_KEISOKU_TANI.A_KYOKUSEI,"
    + "     E_KEIHOUSBT_A.A_KEIHOUSBT_NM as A_KEIHOUSBT_NM_A,"
    + "     E_KEIHOUSBT_B.A_KEIHOUSBT_NM as A_KEIHOUSBT_NM_B,"
    + "     E_KEIHOUSBT_C.A_KEIHOUSBT_NM as A_KEIHOUSBT_NM_C,"
    //v3_2-35 修正行
    //+ "     E_KEIHOUSBT_D.A_KEIHOUSBT_NM as A_KEIHOUSBT_NM_D,"
    + "     E_KEIHOUSBT_D.A_KEIHOUSBT_NM as A_KEIHOUSBT_NM_D"
    //v3_2-35 削除開始
    //+ "     E_TAIO_BUNRUI_A.A_TAIOUBUNRUI_NM as A_TAIOUBUNRUI_NM_A, "
    //+ "     E_TAIO_BUNRUI_B.A_TAIOUBUNRUI_NM as A_TAIOUBUNRUI_NM_B, "
    //+ "     E_TAIO_BUNRUI_C.A_TAIOUBUNRUI_NM as A_TAIOUBUNRUI_NM_C, "
    //+ "     E_TAIO_BUNRUI_D.A_TAIOUBUNRUI_NM as A_TAIOUBUNRUI_NM_D "
    //v3_2-35 削除終了
    + " FROM"
    + "     E_KEISOKU"
    + "     LEFT JOIN E_KEIHOUSBT E_KEIHOUSBT_A ON"
    + "         (E_KEIHOUSBT_A.A_KEIHOUSBT_CD = E_KEISOKU.A_KN_UP_KHSBT_CD)"
    + "     LEFT JOIN E_KEIHOUSBT E_KEIHOUSBT_B ON"
    + "         (E_KEIHOUSBT_B.A_KEIHOUSBT_CD = E_KEISOKU.A_HZ_UP_KHSBT_CD)"
    + "     LEFT JOIN E_KEIHOUSBT E_KEIHOUSBT_C ON"
    + "         (E_KEIHOUSBT_C.A_KEIHOUSBT_CD = E_KEISOKU.A_KN_DN_KHSBT_CD)"
    + "     LEFT JOIN E_KEIHOUSBT E_KEIHOUSBT_D ON"
    + "         (E_KEIHOUSBT_D.A_KEIHOUSBT_CD = E_KEISOKU.A_HZ_DN_KHSBT_CD)"
    //v3_2-35 削除開始
    //+ "     LEFT JOIN E_TAIO_BUNRUI E_TAIO_BUNRUI_A ON"
    //+ "         (E_TAIO_BUNRUI_A.A_TAIOUBUNRUI_CD = E_KEISOKU.A_KN_UP_THBRI_CD)"
    //+ "     LEFT JOIN E_TAIO_BUNRUI E_TAIO_BUNRUI_B ON"
    //+ "         (E_TAIO_BUNRUI_B.A_TAIOUBUNRUI_CD = E_KEISOKU.A_HZ_UP_THBRI_CD)"
    //+ "     LEFT JOIN E_TAIO_BUNRUI E_TAIO_BUNRUI_C ON"
    //+ "         (E_TAIO_BUNRUI_C.A_TAIOUBUNRUI_CD = E_KEISOKU.A_KN_DN_THBRI_CD)"
    //+ "     LEFT JOIN E_TAIO_BUNRUI E_TAIO_BUNRUI_D ON"
    //+ "         (E_TAIO_BUNRUI_D.A_TAIOUBUNRUI_CD = E_KEISOKU.A_HZ_DN_THBRI_CD)"
    //v3_2-35 削除終了
    + "     INNER JOIN E_KEISOKU_TANI ON"
    + "         (E_KEISOKU_TANI.A_KEISOKUTANI_CD = E_KEISOKU.A_KEISOKUTANI_CD)"
    + "     INNER JOIN E_KEISOKUNAIYO ON"
    + "         (E_KEISOKUNAIYO.A_KEISOKU_CD = E_KEISOKU.A_KEISOKU_CD)"
    + " WHERE"
    + "     E_KEISOKU.A_SOTI_ID = ?";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MeasInfoGetDAO(String newUserId) {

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

        MeasInfoGetBO selectBO = (MeasInfoGetBO)bo;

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
            MeasInfoGetBO row = new MeasInfoGetBO();

            row.setSotiId(rsW.getString("A_SOTI_ID")); // 監視装置ＩＤ
            row.setOid(rsW.getString("A_OID")); // ＯＩＤ
            row.setKeisokuId(rsW.getString("A_KEISOKU_ID")); // 計測ＩＤ
            row.setKeisokuCd(rsW.getIntNull("A_KEISOKU_CD")); // 計測内容CD
            row.setKeisokutansisbtCd(rsW.getByteNull("A_KEISOKUTANSISBT_CD")); // 計測端子種別CD
            row.setKeisokutaniCd(rsW.getShortNull("A_KEISOKUTANI_CD")); // 計測単位CD
            row.setBairitu(rsW.getBigDecimal("A_BAIRITU")); // 倍率
            row.setKnUpFlg(rsW.getByteNull("A_KN_UP_FLG")); // 監視上限しきい値対象フラグ
            row.setKnUpValue(rsW.getBigDecimal("A_KN_UP_VALUE")); // 監視上限しきい値設定値
            row.setKnUpKhsbtCd(rsW.getShortNull("A_KN_UP_KHSBT_CD")); // 監視上限しきい値警報種別CD
            //v3_2-35 削除行
            //row.setKnUpThbriCd(rsW.getShortNull("A_KN_UP_THBRI_CD")); // 監視上限しきい値対応分類CD
            row.setKnUpTmaskFlg(rsW.getByteNull("A_KN_UP_TMASK_FLG")); // 監視上限しきい値停電マスクフラグ
            row.setKnUpMaskFlg(rsW.getByteNull("A_KN_UP_MASK_FLG")); // 監視上限しきい値作業警報マスクフラグ
            row.setKnUpDelivFlg(rsW.getByteNull("A_KN_UP_DELIV_FLG")); // 監視上限しきい値自動配信対象フラグ
            //v3_2-16 削除行
            //row.setKnUpTaioFlg(rsW.getByteNull("A_KN_UP_TAIO_FLG")); // 監視上限しきい値自動対応管理フラグ
            row.setKnUpMacroFlg(rsW.getByteNull("A_KN_UP_MACRO_FLG")); // 監視上限しきい値マクロ警報対象フラグ
            row.setKnDnFlg(rsW.getByteNull("A_KN_DN_FLG")); // 監視下限しきい値対象フラグ
            row.setKnDnValue(rsW.getBigDecimal("A_KN_DN_VALUE")); // 監視下限しきい値設定値
            row.setKnDnKhsbtCd(rsW.getShortNull("A_KN_DN_KHSBT_CD")); // 監視下限しきい値警報種別CD
            //v3_2-35 削除行
            //row.setKnDnThbriCd(rsW.getShortNull("A_KN_DN_THBRI_CD")); // 監視下限しきい値対応分類CD
            row.setKnDnTmaskFlg(rsW.getByteNull("A_KN_DN_TMASK_FLG")); // 監視下限しきい値停電マスクフラグ
            row.setKnDnMaskFlg(rsW.getByteNull("A_KN_DN_MASK_FLG")); // 監視下限しきい値作業警報マスクフラグ
            row.setKnDnDelivFlg(rsW.getByteNull("A_KN_DN_DELIV_FLG")); // 監視下限しきい値自動配信対象フラグ
            //v3_2-16 削除行
            //row.setKnDnTaioFlg(rsW.getByteNull("A_KN_DN_TAIO_FLG")); // 監視下限しきい値自動対応管理フラグ
            row.setKnDnMacroFlg(rsW.getByteNull("A_KN_DN_MACRO_FLG")); // 監視下限しきい値マクロ警報対象フラグ
            row.setHzUpFlg(rsW.getByteNull("A_HZ_UP_FLG")); // 保全上限しきい値対象フラグ
            row.setHzUpValue(rsW.getBigDecimal("A_HZ_UP_VALUE")); // 保全上限しきい値設定値
            row.setHzUpKhsbtCd(rsW.getShortNull("A_HZ_UP_KHSBT_CD")); // 保全上限しきい値警報種別CD
            //v3_2-35 削除行
            //row.setHzUpThbriCd(rsW.getShortNull("A_HZ_UP_THBRI_CD")); // 保全上限しきい値対応分類CD
            row.setHzUpTmaskFlg(rsW.getByteNull("A_HZ_UP_TMASK_FLG")); // 保全上限しきい値停電マスクフラグ
            row.setHzUpMaskFlg(rsW.getByteNull("A_HZ_UP_MASK_FLG")); // 保全上限しきい値作業警報マスクフラグ
            row.setHzUpDelivFlg(rsW.getByteNull("A_HZ_UP_DELIV_FLG")); // 保全上限しきい値自動配信対象フラグ
            //v3_2-16 削除行
            //row.setHzUpTaioFlg(rsW.getByteNull("A_HZ_UP_TAIO_FLG")); // 保全上限しきい値自動対応管理フラグ
            row.setHzUpMacroFlg(rsW.getByteNull("A_HZ_UP_MACRO_FLG")); // 保全上限しきい値マクロ警報対象フラグ
            row.setHzDnFlg(rsW.getByteNull("A_HZ_DN_FLG")); // 保全下限しきい値対象フラグ
            row.setHzDnValue(rsW.getBigDecimal("A_HZ_DN_VALUE")); // 保全下限しきい値設定値
            row.setHzDnKhsbtCd(rsW.getShortNull("A_HZ_DN_KHSBT_CD")); // 保全下限しきい値警報種別CD
            //v3_2-35 削除行
            //row.setHzDnThbriCd(rsW.getShortNull("A_HZ_DN_THBRI_CD")); // 保全下限しきい値対応分類CD
            row.setHzDnTmaskFlg(rsW.getByteNull("A_HZ_DN_TMASK_FLG")); // 保全下限しきい値停電マスクフラグ
            row.setHzDnMaskFlg(rsW.getByteNull("A_HZ_DN_MASK_FLG")); // 保全下限しきい値作業警報マスクフラグ
            row.setHzDnDelivFlg(rsW.getByteNull("A_HZ_DN_DELIV_FLG")); // 保全下限しきい値自動配信対象フラグ
            //v3_2-16 削除行
            //row.setHzDnTaioFlg(rsW.getByteNull("A_HZ_DN_TAIO_FLG")); // 保全下限しきい値自動対応管理フラグ
            row.setHzDnMacroFlg(rsW.getByteNull("A_HZ_DN_MACRO_FLG")); // 保全下限しきい値マクロ警報対象フラグ
            row.setKeisokuNm(rsW.getString("A_KEISOKU_NM")); // 計測内容名称
            row.setKeisokutaniNm(rsW.getString("A_KEISOKUTANI_NM")); // 計測単位名称
            row.setKyokusei(rsW.getString("A_KYOKUSEI")); // 極性
            row.setKeihousbtNmA(rsW.getString("A_KEIHOUSBT_NM_A")); // 警報種別名称
            row.setKeihousbtNmB(rsW.getString("A_KEIHOUSBT_NM_B")); // 警報種別名称
            row.setKeihousbtNmC(rsW.getString("A_KEIHOUSBT_NM_C")); // 警報種別名称
            row.setKeihousbtNmD(rsW.getString("A_KEIHOUSBT_NM_D")); // 警報種別名称
            //v3_2-35 削除開始
            //row.setTaioubunruiNmA(rsW.getString("A_TAIOUBUNRUI_NM_A")); // 対応分類名称
            //row.setTaioubunruiNmB(rsW.getString("A_TAIOUBUNRUI_NM_B")); // 対応分類名称
            //row.setTaioubunruiNmC(rsW.getString("A_TAIOUBUNRUI_NM_C")); // 対応分類名称
            //row.setTaioubunruiNmD(rsW.getString("A_TAIOUBUNRUI_NM_D")); // 対応分類名称
            //v3_2-35 削除終了
            lst.add(row);
        }

        return lst;
    }
}

/*
 * $Log: MeasInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
