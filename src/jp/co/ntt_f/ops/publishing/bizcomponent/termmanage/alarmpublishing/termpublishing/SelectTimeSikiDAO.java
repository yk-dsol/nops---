package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWIII-0561SI 追加行
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
//CWIII-0561SI 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.common.AlarmTimeThresholdBO;

/**
 * <p>[概 要] 時間しきい値履歴より、時間しきい値情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/1 CWK2-0227PT 対応。<br>
 *            2017/12/26 CWIII-0561SI 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 戸谷 孝太郎
 * @author 2017/12/26 飯島 健一 CWIII-0561SI 対応
 * @see AbstractSelectDAO
 */
public final class SelectTimeSikiDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "時間しきい値履歴検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectTimeSikiDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectTimeSikiDAO(String newFunctionName, String newUserId) {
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

        // CWIII-0561SI 追加開始
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        String schemaName = "";

        PublisherParameterBO param = (PublisherParameterBO) bo;
        if (param.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
            schemaName = dscProxy.getPrimarySchema() + ".";
        } else if (param.getOpcSbtCd() == OpsSbtCdConstants.WEST) {
            schemaName = dscProxy.getSecondarySchema() + ".";
        }
        // CWIII-0561SI 追加終了

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectTimeSikiDAO"));
        sb.append("T.A_SETTEISBT_CD1, ");
        sb.append("T.A_TM1_VALUE, ");
        sb.append("T.A_SETTEISBT_CD2, ");
        sb.append("T.A_TM2_VALUE ");

        sb.append("FROM ");
        // CWIII-0561SI 修正行
        //sb.append("E_TIME_SIKI T ");
        sb.append(schemaName + "E_TIME_SIKI T ");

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
 * $Log$
 */