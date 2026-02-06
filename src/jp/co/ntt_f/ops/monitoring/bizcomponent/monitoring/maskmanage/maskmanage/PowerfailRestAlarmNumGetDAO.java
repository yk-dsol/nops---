package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// CWK2-0116 MA 追加行
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電解除警報発生件数取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/10/25 CWK2-0116 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/10/25 鈴木 加奈 CWK2-0116 MA 故障対応
 */
final class PowerfailRestAlarmNumGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailRestAlarmNumGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電解除警報発生件数取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "PowerfailRestAlarmNumGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailRestAlarmNumGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailRestAlarmNumGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // 定数定義の変数です。
        final int cancel = TidenMskFlgConstants.FLG_RELEASE;          // 停電マスクフラグ = "解除"
        final int commtrbl = KeihouSbtCdConstants.COMM_TROUBLE;       // 警報種別CD = "通信異常
        final int engope = TikiTansiSbtCdConstants.ENGINE_OPERATION;  // 地気端子種別CD = "エンジン運転"
        final int engtrbl = TikiTansiSbtCdConstants.ENGINE_TROUBLE;   // 地気端子種別CD = "エンジン故障"
        // CWK2-0116 MA 追加行
        final int gen = HeHuFlgConstants.GENERATING;                  // 発生復旧フラグ = "発生"

        // パラメータBOから電力共有親ビルを取り出します。
        PowerfailRestAlarmSrchBilBO param = (PowerfailRestAlarmSrchBilBO)bo;
        String comElecBilId = param.getComElecBilId();


        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append (" COUNT(*) AS CNT");
        selectSQL.append(" FROM ");

        // 自ビルおよび電力共有親ビルの停電解除警報 -> 発生中警報Eを検索
        selectSQL.append("(SELECT ROWID FROM E_KEIHO");
        selectSQL.append(" WHERE A_TIDENMSK_FLG = ").append(cancel); // "解除"
        // CWK2-0116 MA 追加行
        selectSQL.append(" AND A_KEIHOUSBT_CD <> ").append(commtrbl); // "通信異常"
        selectSQL.append(" AND (A_BILL_ID = ?");     // 1 自ビルID

        if (comElecBilId != null) {
            selectSQL.append(" OR A_BILL_ID = ?");   // 2 電力共有親ビルIDが存在する場合、追加
        }
        selectSQL.append(" )");
        // CWK2-0116 MA 追加開始
        selectSQL.append(" UNION ALL");
        selectSQL.append(" SELECT K.ROWID");
        selectSQL.append(" FROM E_KEIHO K,");
        selectSQL.append     (" E_TUSHIN_MNG T");
        selectSQL.append(" WHERE K.A_TIDENMSK_FLG = ").append(cancel); // "解除"
        selectSQL.append(" AND K.A_KEIHOUSBT_CD = ").append(commtrbl); // "通信異常"
        selectSQL.append(" AND K.A_KEIHO_ID = T.A_KEIHO_ID");
        selectSQL.append(" AND T.A_HE_HU_FLG = ").append(gen);
        selectSQL.append(" AND (K.A_BILL_ID = ?");     // 1 自ビルID

        if (comElecBilId != null) {
            selectSQL.append(" OR K.A_BILL_ID = ?");   // 2 電力共有親ビルIDが存在する場合、追加
        }
        selectSQL.append(" )");
        // CWK2-0116 MA 追加終了

        // エンジン共有親ビルの停電解除警報 -> 発生中関連警報Eを検索
        selectSQL.append(" UNION ALL");
        selectSQL.append(" SELECT ROWID FROM E_KEIHO_KANREN");
        selectSQL.append(" WHERE A_BILL_ID = ?");    // 3 自ビルID
        selectSQL.append(" AND A_TIDENMSK_FLG = ").append(cancel);        // "解除"
        // CWK2-0116 MA 修正開始
        //selectSQL.append(   " AND ( A_KEIHOUSBT_CD = ").append(commtrbl);    // "通信異常"
        //selectSQL.append(      " OR A_TIKITANSISBT_CD = ").append(engope);   // "エンジン運転"
        selectSQL.append(" AND ( A_TIKITANSISBT_CD = ").append(engope);    // "エンジン運転"
        selectSQL.append    (" OR A_TIKITANSISBT_CD = ").append(engtrbl);  // "エンジン故障"
        selectSQL.append(" )");
        // 装置共有親ビルの停電解除警報 -> 発生中関連警報E、通信異常管理Eを検索
        selectSQL.append(" UNION ALL");
        selectSQL.append(" SELECT K.ROWID");
        selectSQL.append(" FROM E_KEIHO_KANREN K,");
        selectSQL.append     (" E_TUSHIN_MNG T");
        selectSQL.append(" WHERE K.A_BILL_ID = ?");    // 4 自ビルID
        selectSQL.append(" AND K.A_TIDENMSK_FLG = ").append(cancel);        // "解除"
        selectSQL.append(" AND K.A_KEIHOUSBT_CD = ").append(commtrbl);      // "通信異常"
        selectSQL.append(" AND K.A_KEIHO_ID = T.A_KEIHO_ID");
        selectSQL.append(" AND T.A_HE_HU_FLG = ").append(gen);
        // CWK2-0116 MA 修正終了
        selectSQL.append(")");

        return selectSQL.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // パラメータBOから設定項目を取り出します。
        PowerfailRestAlarmSrchBilBO param = (PowerfailRestAlarmSrchBilBO)bo;
        String thisBilId = param.getThisBilId();        // 自ビル
        String comElecBilId = param.getComElecBilId();  // 電力共有親ビル

        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // パラメータをセットする際のインデックスです。
        int paramIndex = 1;

        // 1 発生中警報Eを検索する自ビルIDを設定します。
        psWrap.setString(paramIndex, thisBilId);
        paramIndex++;

        // 2 電力共有親ビルが存在する場合は設定します。
        if (comElecBilId != null) {
            psWrap.setString(paramIndex, comElecBilId);
            paramIndex++;
        }
        // CWK2-0116 MA 追加開始
        // 3 発生中警報Eを検索する自ビルIDを設定します。
        psWrap.setString(paramIndex, thisBilId);
        paramIndex++;

        // 4 電力共有親ビルが存在する場合は設定します。
        if (comElecBilId != null) {
            psWrap.setString(paramIndex, comElecBilId);
            paramIndex++;
        }
        // CWK2-0116 MA 追加終了

        // 5 発生中関連警報Eを検索する自ビルIDを設定します。
        psWrap.setString(paramIndex, thisBilId);

        // CWK2-0116 MA 追加行
        // 6 発生中関連警報Eを検索する自ビルIDを設定します。
        psWrap.setString(++paramIndex, thisBilId);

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

        List list = new ArrayList();
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        // COUNT文なので必ず1行だけが返されます。
        rsWrap.next();
        list.add(rsWrap.getIntegerClass("CNT"));

        return list;
    }

}

/*
 * $Log: PowerfailRestAlarmNumGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
