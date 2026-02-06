package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.BarcdEquipInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.InstBilInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] バーコード設備情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class BarcdEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BarcdEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "バーコード設備情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "BarcdEquipInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(BarcdEquipInfoGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public BarcdEquipInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // 実行パラメータ
        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT");
        sql.append(HINT);
        sql.append(" KB.A_SITEN_CD");
        sql.append(" ,NVL(SI.A_SITEN_NM, '？？？？？') A_SITEN_NM");
        sql.append(" ,SI.A_OPSSBT_CD");
        sql.append(" ,KB.A_EIGYO_CD");
        sql.append(" ,NVL(EI.A_EIGYO_NM, '？？？？？') A_EIGYO_NM");
        sql.append(" ,KB.A_SC_CD");
        sql.append(" ,NVL(SC.A_SC_NM, '？？？？？？？？？？') A_SC_NM");
        sql.append(" ,KB.A_BILL_ID");
        sql.append(" ,KB.A_BILL_NM");
        sql.append(" ,KB.A_BILL_KNM");
        sql.append(" ,KB.A_BLRANK_CD");
        sql.append(" ,KB.A_ENGINE_FLG");
        sql.append(" ,NVL(EN.A_ENGINE_NM, '？？？？？') A_ENGINE_NM");
        sql.append(" ,KB.A_SISNKAI_CD B_SISNKAI_CD");
        sql.append(" ,NVL(BS.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') B_SISNKAI_NM");
        sql.append(" ,SO.A_SOTI_ID");
        sql.append(" ,SO.A_FLOOR_CD");
        sql.append(" ,SO.A_SOTIGN_CD");
        sql.append(" ,NVL(PF.A_FLOOR_NM, '？？？？？') A_FLOOR_NM");
        sql.append(" ,NVL(PG.A_SOTIGN_NM, '？？？？？？？？？？？？') A_SOTIGN_NM");
        sql.append(" ,SO.A_KIKI_CD");
        sql.append(" ,SO.A_SOT_NM1");
        sql.append(" ,SO.A_SOT_NM2");
        sql.append(" ,SO.A_GOKI");
        sql.append(" ,SO.A_SISNKAI_CD S_SISNKAI_CD");
        sql.append(" ,SO.A_SISNJGSH_CD");
        sql.append(" ,NVL(PS.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') S_SISNKAI_NM");
        sql.append(" ,NVL(SJ.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') A_SISNJGSH_NM");
        sql.append(" ,SO.A_UNIT_SU");
        sql.append(" ,SO.A_UNIT_SYU_MDT");
        sql.append(" ,SO.A_SOTI_IF_CD");
        sql.append(" FROM");
        sql.append(" E_SOTI SO");
        sql.append(" ,E_STFOOR PF");
        sql.append(" ,E_SOTIGN PG");
        sql.append(" ,E_SISNKAI BS");
        sql.append(" ,E_SISNJGSH SJ");
        sql.append(" ,E_KIKIBILL KB");
        sql.append(" ,E_SITEN SI");
        sql.append(" ,E_EIGYO EI");
        sql.append(" ,E_SC SC");
        sql.append(" ,E_SISNKAI PS");
        sql.append(" ,E_ENGINE EN");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" ,E_OK_KAN_SET_SISN CKKS");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" ,E_OK_KOAREA CKKA");
        }
        sql.append(" WHERE");
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" SO.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
            sql.append(" AND");
        }
        sql.append(" SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND PF.A_FLOOR_CD(+) = SO.A_FLOOR_CD");
        sql.append(" AND PG.A_SOTIGN_CD(+) = SO.A_SOTIGN_CD");
        sql.append(" AND PS.A_SISNKAI_CD(+) = SO.A_SISNKAI_CD");
        sql.append(" AND PS.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SJ.A_SISNJGSH_CD(+) = SO.A_SISNJGSH_CD");
        sql.append(" AND SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND KB.A_BILL_ID = SO.A_BILL_ID");

        if (paramBO.getSitenCd() != NullValueConstants.INT_NULL) {
            // ブロック支店CDが設定されている場合
            sql.append(" AND KB.A_SITEN_CD = ?");
        }
        if (paramBO.getEigyoCd() != NullValueConstants.INT_NULL) {
            // 県域支店CDが設定されている場合
            sql.append(" AND KB.A_EIGYO_CD = ?");
        }
        if (paramBO.getScCd() != null && paramBO.getScCd().length > 0) {
            // サービスセンタCDが設定されている場合
            sql.append(" AND KB.A_SC_CD IN (");
            for (int i = 0; i < paramBO.getScCd().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND KB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SI.A_SITEN_CD(+) = KB.A_SITEN_CD");
        sql.append(" AND SI.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND EI.A_EIGYO_CD(+) = KB.A_EIGYO_CD");
        sql.append(" AND EI.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SC.A_SC_CD(+) = KB.A_SC_CD");
        sql.append(" AND SC.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND BS.A_SISNKAI_CD(+) = KB.A_SISNKAI_CD");
        sql.append(" AND BS.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND EN.A_ENGINE_FLG(+) = KB.A_ENGINE_FLG");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CKKS.A_TERM_ID = ?");
            sql.append(" AND CKKS.A_SISNKAI_CD = SO.A_SISNKAI_CD");
        }

        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CKKA.A_TERM_ID = ?");
            sql.append(" AND CKKA.A_BILL_ID = KB.A_BILL_ID");
        }
        sql.append(" ORDER BY");
        sql.append(" SO.A_FLOOR_CD");
        sql.append(" ,SO.A_KIKI_CD");
        sql.append(" ,SO.A_GOKI");

        return sql.toString();
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] static フィールド SQL の "?" を bo から設定します。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;
        int index = 1;

        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }

        if (paramBO.getSitenCd() != NullValueConstants.INT_NULL) {
            //  ブロック支店CDが設定されている場合
            ps.setInt(index++, paramBO.getSitenCd());
        }
        if (paramBO.getEigyoCd() != NullValueConstants.INT_NULL) {
            //  県域支店CDが設定されている場合
            ps.setInt(index++, paramBO.getEigyoCd());
        }
        if (paramBO.getScCd() != null && paramBO.getScCd().length > 0) {
            //  サービスセンタCDが設定されている場合
            for (int i = 0; i < paramBO.getScCd().length; i++) {
                ps.setInt(index++, paramBO.getScCd()[i]);
            }
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();

        if (rs != null) {

            ResultSetWrap rsw = new ResultSetWrap(rs);
            while (rsw.next()) {

                // バーコード設備情報取得結果を作成
                BarcdEquipInfoGetRsltBO rec = new BarcdEquipInfoGetRsltBO();

                InstBilInfoBO inst = new InstBilInfoBO();
                // ブロック支店ＣＤを設定
                inst.setSitenCd(rsw.getIntNull("A_SITEN_CD"));
                // ブロック支店名称を設定
                inst.setSitenNm(rsw.getString("A_SITEN_NM"));
                // 東西ＯＰＣ識別ＣＤを設定
                inst.setOpssbtCd(rsw.getIntNull("A_OPSSBT_CD"));
                // 県域支店ＣＤを設定
                inst.setEigyoCd(rsw.getIntNull("A_EIGYO_CD"));
                // 県域支店名称を設定
                inst.setEigyoNm(rsw.getString("A_EIGYO_NM"));
                // サービスセンタＣＤを設定
                inst.setScCd(rsw.getIntNull("A_SC_CD"));
                // サービスセンタ名称を設定
                inst.setScNm(rsw.getString("A_SC_NM"));
                // ビルＩＤを設定
                inst.setBillId(rsw.getString("A_BILL_ID"));
                // ビル名称を設定
                inst.setBillNm(rsw.getString("A_BILL_NM"));
                // ビル読み仮名を設定
                inst.setBillKnm(rsw.getString("A_BILL_KNM"));
                // ビルランクＣＤを設定
                inst.setBlrankCd(rsw.getIntNull("A_BLRANK_CD"));
                // エンジン有無を設定
                inst.setEngineFlg(rsw.getIntNull("A_ENGINE_FLG"));
                // エンジン有無名称を設定
                inst.setEngineNm(rsw.getString("A_ENGINE_NM"));
                // 資産管理会社ＣＤを設定
                inst.setSisnkaiCd(rsw.getIntNull("B_SISNKAI_CD"));
                // 資産管理会社名称を設定
                inst.setSisnkaiNm(rsw.getString("B_SISNKAI_NM"));

                rec.setInstBilInfoBO(inst);

                // 表示装置情報を設定
                DispEquipInfoBO disp = new DispEquipInfoBO();
                // 監視装置ＩＤを設定
                disp.setDivId(rsw.getString("A_SOTI_ID"));
                // 設置フロアＣＤを設定
                disp.setFloorCd(rsw.getIntNull("A_FLOOR_CD"));
                // 装置群ＣＤを設定
                disp.setSotignCd(rsw.getIntNull("A_SOTIGN_CD"));
                // 設置フロア名称を設定
                disp.setFloorNm(rsw.getString("A_FLOOR_NM"));
                // 装置群名称を設定
                disp.setSotignNm(rsw.getString("A_SOTIGN_NM"));
                // 機器品名ＣＤを設定
                disp.setKikiCd(rsw.getLongNull("A_KIKI_CD"));
                // 監視装置名称（共有）を設定
                disp.setDivNm1(rsw.getString("A_SOT_NM1"));
                // 監視装置名称（個別）を設定
                disp.setDivNm2(rsw.getString("A_SOT_NM2"));
                // 号器を設定
                disp.setGoki(rsw.getIntNull("A_GOKI"));
                // 資産管理会社ＣＤを設定
                disp.setSisnkaiCd(rsw.getIntNull("S_SISNKAI_CD"));
                // 資産管理事業所ＣＤを設定
                disp.setSisnjgshCd(rsw.getIntNull("A_SISNJGSH_CD"));
                // 資産管理会社名称を設定
                disp.setSisnkaiNm(rsw.getString("S_SISNKAI_NM"));
                // 資産管理事業所名称を設定
                disp.setSisnjgshNm(rsw.getString("A_SISNJGSH_NM"));
                // ユニット数を設定
                disp.setUnitSu(rsw.getIntNull("A_UNIT_SU"));
                // ユニット数取得日時を設定
                disp.setUnitSyuMdt(rsw.getTimestamp("A_UNIT_SYU_MDT"));
                // 設備Ｉ／Ｆ種別を設定
                disp.setSotiIfCd(rsw.getIntNull("A_SOTI_IF_CD"));

                rec.setDispEquipInfoBO(disp);

                list.add(rec);
            }

        }
        return list;
    }
}

/*
 * $Log: BarcdEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */