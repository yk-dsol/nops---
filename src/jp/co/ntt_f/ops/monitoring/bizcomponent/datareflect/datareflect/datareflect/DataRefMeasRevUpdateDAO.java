package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateCommon;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測Enより最新のしきい値設定値を求め、警報計測値履歴Enを更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/20 v2_2-28新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 増子 涼介 v2_2-28初版
 */
final class DataRefMeasRevUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataRefMeasRevUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "しきい値設定値更新処理";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createUpdHint("", "DataRefMeasRevUpdateDAO");

    /**
     * テーブルロック用（検索）の SQL 文です。
     */
    private StringBuffer ssql = new StringBuffer("selectSQL");
    

    /**
     * 更新用の SQL 文です。
     */
    private StringBuffer usql = new StringBuffer("updateSQL");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public DataRefMeasRevUpdateDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataRefMeasRevUpdateDAO.class);

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 条件に応じて動的に生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 警報計測値履歴En更新処理
     */
    protected String createLockSql(IBusinessObject bo) {

        //検索を開始します。
        ssql = new StringBuffer();
        ssql.append("SELECT ").append(HINT).append("A_SETTEI_JYOTAISBT_CD ");   //設定値状態識別ＣＤ
        ssql.append("A_SIKI_VALUE ");                      //しきい値設定値
        ssql.append("FROM E_KIKEISOKUR ");                 //警報計測値履歴En
        ssql.append("WHERE A_KEISOKU_RID = ? ");           //警報計測値履歴ＩＤ
        ssql.append("FOR UPDATE");

        if (MHH.isDebug()) {
            MHH.debug("【テーブルロック用の検索処理です】" + ssql.toString());
        }

        return ssql.toString();
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 条件に応じて動的に生成します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 警報計測値履歴En更新処理
     */
    protected String createSql(IBusinessObject bo) {
        // BOから判定に使用する項目を取り出します。
        DataRefMeasRevUpdateBO param = (DataRefMeasRevUpdateBO)bo;

        //更新を開始します。
        usql = new StringBuffer();
        usql.append("UPDATE ").append(HINT).append("E_KIKEISOKUR ");   //警報計測値履歴En
        usql.append("SET A_SETTEI_JYOTAISBT_CD = ? ");                 //設定値状態識別ＣＤ
        //対象の場合です。
        if (param.getTaishoFlg() == 1) {
            usql.append(", A_SIKI_VALUE = ? ");                        //しきい値設定値
        }
        usql.append(", A_REC_TIMESTAMP = SYSDATE ");                   //レコード更新日時
        usql.append(", A_REC_UPDATE_ID = ' " + MonitorDataCreateCommon.DATA_REFRECT + "'");   //レコード更新者
        usql.append("WHERE A_KEISOKU_RID = ? ");                       //警報計測値履歴ＩＤ

        if (MHH.isDebug()) {
            MHH.debug("【警報計測値履歴En更新処理です】" + param.toString());
        }

        return usql.toString();
    }

    /**
     * <p>[概 要] 更新処理を行うＳＱＬを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo ビジネスオブジェクト
     * @return newPs パラメタを設定するプリペアドステートメント
     * @throws SQLException
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo)
        throws SQLException {
        DataRefMeasRevUpdateBO param = (DataRefMeasRevUpdateBO)newBo;

        int index = 1;

        newPs.setInt(index++, param.getSetteiJyotaisbtCd());
        //対象の場合です。
        if (param.getTaishoFlg() == 1) {
            newPs.setBigDecimal(index++, param.getSikiValue());
        }
        newPs.setLong(index++, param.getKeisokuRid());

        if (MHH.isDebug()) {
            MHH.debug("【しきい値対象フラグが対象／対象外の場合の更新処理結果を返します】" + param.toString());
        }

        return newPs;
    }

    /**
     * <p>[概 要] テーブルロック用の検索処理を行うＳＱＬを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo ビジネスオブジェクト
     * @return newPs パラメタを設定するプリペアドステートメント
     * @throws SQLException
     */
    protected PreparedStatement setLockParameter(PreparedStatement newPs, IBusinessObject newBo)
        throws SQLException {
        DataRefMeasRevUpdateBO param = (DataRefMeasRevUpdateBO)newBo;

        int index = 1;

        newPs.setLong(index++, param.getKeisokuRid());      //警報計測値履歴ＩＤ

        if (MHH.isDebug()) {
            MHH.debug("【テーブルロック用の検索処理結果を返します】" + param.toString());
        }

        return newPs;
    }
}
/*
 * $Log: DataRefMeasRevUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.4  2007/01/31 03:05:44  r-masuko
 * JTEST Complete
 *
 * Revision 1.3  2007/01/29 03:47:02  r-masuko
 * CD Complete
 *
 */