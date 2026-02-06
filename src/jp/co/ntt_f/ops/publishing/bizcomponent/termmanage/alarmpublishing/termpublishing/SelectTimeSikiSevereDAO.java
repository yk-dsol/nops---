package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.common.AlarmTimeThresholdBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 激甚時に時間しきい値履歴より、時間しきい値情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/1 CWK2-0227PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @see AbstractSelectDAO
 */
public final class SelectTimeSikiSevereDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectTimeSikiSevereDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "激甚時時間しきい値履歴検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectTimeSikiSevereDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectTimeSikiSevereDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        String primarySchemeName = dscProxy.getPrimarySchema() + ".";
        String secondarySchemeName = dscProxy.getSecondarySchema() + ".";

        StringBuffer sb = new StringBuffer();

        // プライマリスキーマ
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectTimeSikiSevereDAO") + " ");
        sb.append("T.A_SETTEISBT_CD1, ");
        sb.append("T.A_TM1_VALUE, ");
        sb.append("T.A_SETTEISBT_CD2, ");
        sb.append("T.A_TM2_VALUE ");

        sb.append("FROM ");
        sb.append(primarySchemeName + "E_TIME_SIKI T ");

        sb.append("WHERE ");
        sb.append("T.A_KEIHO_ID = ? ");

        sb.append("UNION ");

        // セカンダリスキーマ
        sb.append("SELECT ");
        sb.append("T.A_SETTEISBT_CD1, ");
        sb.append("T.A_TM1_VALUE, ");
        sb.append("T.A_SETTEISBT_CD2, ");
        sb.append("T.A_TM2_VALUE ");

        sb.append("FROM ");
        sb.append(secondarySchemeName + "E_TIME_SIKI T ");

        sb.append("WHERE ");
        sb.append("T.A_KEIHO_ID = ? ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        PublisherParameterBO param = (PublisherParameterBO)ibo;

        int index = 1;
        ps.setLong(index++, param.getKeihoId());
        ps.setLong(index++, param.getKeihoId());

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

        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        List list = new ArrayList();
        AlarmTimeThresholdBO timeSikiInfo = new AlarmTimeThresholdBO();

        while (rs.next()) {
            timeSikiInfo.setSetteisbtCd1(rsWrap.getInt("A_SETTEISBT_CD1"));
            timeSikiInfo.setTm1Value(rsWrap.getIntNull("A_TM1_VALUE"));
            timeSikiInfo.setSetteisbtCd2(rsWrap.getInt("A_SETTEISBT_CD2"));
            timeSikiInfo.setTm2Value(rsWrap.getIntNull("A_TM2_VALUE"));

            list.add(timeSikiInfo);

            if (MHH.isDebug()) {
                MHH.debug(timeSikiInfo.toString());
            }
        }

        return list;
    }
}

/*
 * $Log: SelectTimeSikiSevereDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
