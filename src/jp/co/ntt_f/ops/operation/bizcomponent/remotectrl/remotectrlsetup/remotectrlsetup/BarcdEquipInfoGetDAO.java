package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.remotectrlsetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.RelayFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.EquipInfoBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.remotectrlsetup.IBarcdEquipInfoGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] バーコード設備情報取得データアクセスオブジェクトクラスです。</p>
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
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
        "BarcdEquipInfoGetDAO");

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "バーコード設備情報取得";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(BarcdEquipInfoGetDAO.class);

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

        IBarcdEquipInfoGetBO barcdEquipInfoGetBO = (IBarcdEquipInfoGetBO) bo;

        String[] sotiId = barcdEquipInfoGetBO.getSotiId();

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(HINT);
        sb.append(" A.A_SITEN_CD");
        sb.append(", A.A_EIGYO_CD");
        sb.append(", A.A_SC_CD");
        sb.append(", A.A_BILL_ID");
        sb.append(", A.A_SOTI_ID");
        sb.append(", A.A_SOT_NM1");
        sb.append(", A.A_SOT_NM2");
        sb.append(", A.A_GOKI");
        sb.append(", A.A_SOTIGN_CD");
        sb.append(", B.A_SOTIGN_NM");
        sb.append(", A.A_FLOOR_CD");
        sb.append(", C.A_FLOOR_NM");
        sb.append(", A.A_SISNKAI_CD");
        sb.append(", D.A_SISNKAI_NM");
        sb.append(", A.A_SOTIKBN_CD");
        sb.append(", A.A_KIKI_CD");
        sb.append(", E.A_CODE_PROP1");
        sb.append(" FROM");
        sb.append(" E_SOTI A");
        sb.append(", E_SOTIGN B");
        sb.append(", E_STFOOR C");
        sb.append(", E_SISNKAI D");
        sb.append(", E_MULTIPURP_CODE E");
        sb.append(", E_SERIAL F");
        sb.append(" WHERE");
        sb.append(" A.A_GENYOU_FLG = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        // シリアル制御装置用の検索条件
        sb.append(" AND F.A_SOTI_ID = A.A_SOTI_ID");
        sb.append(" AND F.A_SEIGYOGRP_CD = A.A_SEIGYOGRP_CD");
        sb.append(" AND A.A_SOTIGN_CD = B.A_SOTIGN_CD(+)");   // 装置群ＣＤ
        sb.append(" AND A.A_FLOOR_CD = C.A_FLOOR_CD(+)");     // 設置フロア
        sb.append(" AND A.A_SISNKAI_CD = D.A_SISNKAI_CD(+)"); // 資産管理会社
        sb.append(" AND D.A_GENYOU_FLG(+) = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND A.A_SOTIKBN_CD = E.A_CODE_PROP(+)");  // 装置区分
        sb.append(" AND E.A_MULTCODE_ID(+) = '");
        sb.append(MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN);
        sb.append("'");
        sb.append(" AND E.A_YUKO_FROM_DT(+) <= SYSDATE");
        sb.append(" AND E.A_YUKO_END_DT(+) >= SYSDATE");
        // （監視装置）監視装置ＩＤを設定
        if (sotiId != null) {
            sb.append(" AND A.A_SOTI_ID IN ( ");
            for (int i = 0; i < sotiId.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("?");
            }
            sb.append(" )");
        }

        sb.append(" UNION");   // UNION結合

        sb.append(" SELECT");
        sb.append(" A.A_SITEN_CD");
        sb.append(", A.A_EIGYO_CD");
        sb.append(", A.A_SC_CD");
        sb.append(", A.A_BILL_ID");
        sb.append(", A.A_SOTI_ID");
        sb.append(", A.A_SOT_NM1");
        sb.append(", A.A_SOT_NM2");
        sb.append(", A.A_GOKI");
        sb.append(", A.A_SOTIGN_CD");
        sb.append(", B.A_SOTIGN_NM");
        sb.append(", A.A_FLOOR_CD");
        sb.append(", C.A_FLOOR_NM");
        sb.append(", A.A_SISNKAI_CD");
        sb.append(", D.A_SISNKAI_NM");
        sb.append(", A.A_SOTIKBN_CD");
        sb.append(", A.A_KIKI_CD");
        sb.append(", E.A_CODE_PROP1");
        sb.append(" FROM");
        sb.append(" E_SOTI A");
        sb.append(", E_SOTIGN B");
        sb.append(", E_STFOOR C");
        sb.append(", E_SISNKAI D");
        sb.append(", E_MULTIPURP_CODE E");
        sb.append(" WHERE");
        sb.append(" A.A_GENYOU_FLG = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        // リレー制御装置用の検索条件
        sb.append(" AND A.A_RELAY_FLG = ");
        sb.append(RelayFlgConstants.FLAG_ON);
        sb.append(" AND A.A_SOTIGN_CD = B.A_SOTIGN_CD(+)");   // 装置群ＣＤ
        sb.append(" AND A.A_FLOOR_CD = C.A_FLOOR_CD(+)");     // 設置フロア
        sb.append(" AND A.A_SISNKAI_CD = D.A_SISNKAI_CD(+)"); // 資産管理会社
        sb.append(" AND D.A_GENYOU_FLG(+) = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND A.A_SOTIKBN_CD = E.A_CODE_PROP(+)");  // 装置区分
        sb.append(" AND E.A_MULTCODE_ID(+) = '");
        sb.append(MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN);
        sb.append("'");
        sb.append(" AND E.A_YUKO_FROM_DT(+) <= SYSDATE");
        sb.append(" AND E.A_YUKO_END_DT(+) >= SYSDATE");
        // （監視装置）監視装置ＩＤを設定
        if (sotiId != null) {
            sb.append(" AND A.A_SOTI_ID IN ( ");
            for (int i = 0; i < sotiId.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("?");
            }
            sb.append(" )");
        }

        sb.append(" UNION");   // UNION結合

        sb.append(" SELECT");
        sb.append(" A.A_SITEN_CD");
        sb.append(", A.A_EIGYO_CD");
        sb.append(", A.A_SC_CD");
        sb.append(", A.A_BILL_ID");
        sb.append(", A.A_SOTI_ID");
        sb.append(", A.A_SOT_NM1");
        sb.append(", A.A_SOT_NM2");
        sb.append(", A.A_GOKI");
        sb.append(", A.A_SOTIGN_CD");
        sb.append(", B.A_SOTIGN_NM");
        sb.append(", A.A_FLOOR_CD");
        sb.append(", C.A_FLOOR_NM");
        sb.append(", A.A_SISNKAI_CD");
        sb.append(", D.A_SISNKAI_NM");
        sb.append(", A.A_SOTIKBN_CD");
        sb.append(", A.A_KIKI_CD");
        sb.append(", E.A_CODE_PROP1");
        sb.append(" FROM");
        sb.append(" E_SOTI A");
        sb.append(", E_SOTIGN B");
        sb.append(", E_STFOOR C");
        sb.append(", E_SISNKAI D");
        sb.append(", E_MULTIPURP_CODE E");
        sb.append(" WHERE");
        sb.append(" A.A_GENYOU_FLG = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        // ＭＡＣＳ３またはＭＡＣＳ４
        sb.append(" AND A.A_SOTIGN_CD = B.A_SOTIGN_CD(+)");   // 装置群ＣＤ
        sb.append(" AND A.A_FLOOR_CD = C.A_FLOOR_CD(+)");     // 設置フロア
        sb.append(" AND A.A_SISNKAI_CD = D.A_SISNKAI_CD(+)"); // 資産管理会社
        sb.append(" AND D.A_GENYOU_FLG(+) = ");  // 現用フラグ
        sb.append(GenyouFlgConstants.FLAG_ON);
        sb.append(" AND A.A_SOTIKBN_CD = E.A_CODE_PROP");  // 装置区分
        sb.append(" AND E.A_MULTCODE_ID = '");
        sb.append(MultipurpCodeManager.MACS_EQUIPMENT_JUDGE_KBN);
        sb.append("'");
        sb.append(" AND E.A_YUKO_FROM_DT <= SYSDATE");
        sb.append(" AND E.A_YUKO_END_DT >= SYSDATE");
        // （監視装置）監視装置ＩＤを設定
        if (sotiId != null) {
            sb.append(" AND A.A_SOTI_ID IN ( ");
            for (int i = 0; i < sotiId.length; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("?");
            }
            sb.append(" )");
        }

        sb.append(" ORDER BY");
        sb.append(" A_FLOOR_CD");
        sb.append(", A_KIKI_CD");
        sb.append(", A_GOKI");
        sb.append(", A_SISNKAI_CD");
        sb.append(", A_SOTIGN_CD");
        return sb.toString();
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
            ResultSetWrap resultSetWrap = new ResultSetWrap(rs);
            while (resultSetWrap.next()) {

                EquipInfoBO rec = new EquipInfoBO();
                // （監視装置）ブロック支店ＣＤを設定
                rec.setSitenCd(resultSetWrap.getIntNull("A_SITEN_CD"));
                // （監視装置）県域支店ＣＤを設定
                rec.setEigyoCd(resultSetWrap.getIntNull("A_EIGYO_CD"));
                // （監視装置）サービスセンタＣＤを設定
                rec.setScCd(resultSetWrap.getIntNull("A_SC_CD"));
                // （監視装置）ビルＩＤを設定
                rec.setBillId(resultSetWrap.getString("A_BILL_ID"));

                // （監視装置）監視装置ＩＤを設定
                rec.setSotiId(resultSetWrap.getString("A_SOTI_ID"));
                // （監視装置）監視装置名称（共有）を設定
                rec.setSotNm1(resultSetWrap.getString("A_SOT_NM1"));
                // （監視装置）監視装置名称（個別）を設定
                rec.setSotNm2(resultSetWrap.getString("A_SOT_NM2"));
                // （監視装置）号器を設定
                rec.setGoki(resultSetWrap.getIntNull("A_GOKI"));

                // （監視装置）装置群ＣＤを設定
                rec.setSotignCd(resultSetWrap.getIntNull("A_SOTIGN_CD"));
                // （装置群）装置群名称を設定
                rec.setSotignNm(resultSetWrap.getString("A_SOTIGN_NM"));

                // （監視装置）設置フロアＣＤを設定
                rec.setFloorCd(resultSetWrap.getIntNull("A_FLOOR_CD"));
                // （フロア）設置フロア名称を設定
                rec.setFloorNm(resultSetWrap.getString("A_FLOOR_NM"));

                // （監視装置）資産管理会社ＣＤを設定
                rec.setSisnkaiCd(resultSetWrap.getIntNull("A_SISNKAI_CD"));
                // （資産管理会社）資産管理会社名称を設定
                rec.setSisnkaiNm(resultSetWrap.getString("A_SISNKAI_NM"));

                // （監視装置）装置区分ＣＤを設定
                rec.setSotikbnCd(resultSetWrap.getIntNull("A_SOTIKBN_CD"));
                // （監視装置）機器品名ＣＤを設定
                rec.setKikiCd(resultSetWrap.getLongNull("A_KIKI_CD"));

                // ＭＡＣＳ装置判定区分のコードを設定
                rec.setMacsEquipKbn(resultSetWrap.getString("A_CODE_PROP1"));

                list.add(rec);

            }
        }
        return list;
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

        IBarcdEquipInfoGetBO barcdEquipInfoGetBO = (IBarcdEquipInfoGetBO) bo;

        int index = 0;
        // （監視装置）監視装置ＩＤを設定
        String[] sotiId = barcdEquipInfoGetBO.getSotiId();
        if (sotiId != null) {
            for (int i = 0; i < sotiId.length; i++) {
                ps.setString(++index, sotiId[i]);
            }
            for (int j = 0; j < sotiId.length; j++) {
                ps.setString(++index, sotiId[j]);
            }
            for (int j = 0; j < sotiId.length; j++) {
                ps.setString(++index, sotiId[j]);
            }
        }
        return ps;
    }
}

/*
 * $Log: BarcdEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */