package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.message.eis.node.group.MeasAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 計測値履歴計測しきい値登録処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class MeasValHistoryMeasThrhldEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasValHistoryMeasThrhldEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "計測値履歴計測しきい値登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "MeasValHistoryMeasThrhldEntryDAO");

    /**
     * 登録用の SQL 文です。
     */
    private static final String INSERT_SQL =

        "insert " + HINT
            + " into E_KIKEISOKUR "     // 警報計測値履歴Ｅ
            + "(A_KEISOKU_RID,"         // 警報計測値履歴ＩＤ
            + " A_KEISOKU_GID,"         // 警報計測値グループＩＤ
            + " A_KEISOKU_CD,"          // 計測内容ＣＤ
            + " A_KEISOKU_NM,"          // 計測内容名称
            + " A_KEISOKUTANSISBT_CD,"  // 計測端子種別ＣＤ
            + " A_KEISOKUTANI_CD,"      // 計測単位ＣＤ
            + " A_KEISOKUTANI_NM,"      // 計測単位名称
            + " A_KYOKUSEI,"            // 極性
            + " A_KEISOKU,"             // 計測値
            + " A_KEISOKU_ERR_CD,"      // 計測値エラーコード
            + " A_SETTEISBT_CD,"        // 計測値識別ＣＤ
            + " A_SIKI_VALUE,"          // しきい値設定値
            + " A_SETTEI_JYOTAISBT_CD," // 設定値状態識別ＣＤ
            + " A_REC_TIMESTAMP,"       // レコード更新日時
            + " A_REC_UPDATE_ID)"       // レコード更新者
        + " values "
            + "(A_KEISOKU_RID_SEQ.nextval,"
            + " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SYSDATE, ?)";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MeasValHistoryMeasThrhldEntryDAO(String newUserId) {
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
        return INSERT_SQL;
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
    protected PreparedStatement setParameter(
                PreparedStatement ps, IBusinessObject bo) throws SQLException {

        PreparedStatementWrap psw = new PreparedStatementWrap(ps);

        AbstractEditAlarmInfoGroup editAlarmInfoGroup
            = (AbstractEditAlarmInfoGroup)bo;

        MeasAlarmInfoBO measAlarmInfoBO
            = (MeasAlarmInfoBO)editAlarmInfoGroup.getAlarmInfoGroup();

        psw.setLong(1, editAlarmInfoGroup.getKeisokuGid());
        psw.setInt(2, measAlarmInfoBO.getKeihouCd().getValue());
        psw.setString(3, measAlarmInfoBO.getKeihouNm().getValue());
        psw.setByte(4, measAlarmInfoBO.getKeisokutansisbtCd().getValue());
        psw.setShort(5, measAlarmInfoBO.getKeisokutaniCd().getValue());
        psw.setString(6, measAlarmInfoBO.getKeisokutaniNm().getValue());
        psw.setString(7, measAlarmInfoBO.getKyokusei().getValue());
        psw.setString(8, measAlarmInfoBO.getKeisoku().getValue());
        psw.setByte(9, measAlarmInfoBO.getKeisokuErrCd().getValue());
        psw.setByte(10, measAlarmInfoBO.getSetteisbtCd().getValue());
        psw.setString(11, measAlarmInfoBO.getSikiValue().getValue());
        psw.setByte(12, measAlarmInfoBO.getSetteiJyotaisbtCd().getValue());
        psw.setString(13, FunctionConstants.ALARM_ANALYZE_ENTRY_ID);

        return ps;
    }

}

/*
 * $Log: MeasValHistoryMeasThrhldEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
