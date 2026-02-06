package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSibtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouNm;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtNm;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常情報検索クラスです。</p>
 * <p>[詳 細] 検索キーは 通信異常ＣＤ：tushinCd です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
public final class TushinSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TushinSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "TushinSelectDAO");

    /**
     * 通信異常情報検索ＳＱＬ文です。
     */
    private static final String SELECT_SQL =
        "SELECT" + HINT
        +  " E_TUSHIN.A_TUSHIN_CD,"
        +  " E_TUSHIN.A_TUSHIN_NM,"
        +  " E_TUSHIN.A_KEIHOUSBT_CD,"
        +  " E_KEIHOUSBT.A_KEIHOUSBT_NM,"
        +  " E_TUSHIN.A_KEIHO_SIBT_CD,"
        +  " E_TUSHIN.A_KEIHO_SIST_CD,"
        +  " E_TUSHIN.A_TIDENMSK_FLG,"
        +  " E_TUSHIN.A_KEIHO_MSK_FLG"
        + " FROM"
        +  " E_TUSHIN"
        +   " INNER JOIN E_KEIHOUSBT ON ("
        +    " E_TUSHIN.A_KEIHOUSBT_CD = E_KEIHOUSBT.A_KEIHOUSBT_CD)"
        + " WHERE"
        +  " E_TUSHIN.A_TUSHIN_CD = ?";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TushinSelectDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TushinSelectDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public TushinSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 通信異常情報を取得するＳＱＬ文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo 通信異常情報検索ビジネスオブジェクト
     * @return SELECT_SQL 通信異常情報検索ＳＱＬ文
     */
    protected String createSql(IBusinessObject newBo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] ＳＱＬ文にパラメタを設定します。</p>
     * <p>[詳 細] 通信異常情報取得のキーは 通信異常ＣＤ：tushinCd です。
     * <p>[備 考] 特にありません。</p>
     * @param newPs パラメタを設定するプリペアドステートメント
     * @param newBo パラメタ設定用ビジネスオブジェクト（REInfoSelectBO）
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    protected PreparedStatement setParameter(PreparedStatement newPs, IBusinessObject newBo) throws SQLException {

        final int paramTushinCd = 1;

        TushinSelectBO commTrblInfo = (TushinSelectBO) newBo;

        newPs.setShort(paramTushinCd, commTrblInfo.getTushinCd());

        return newPs;
    }

    /**
     * <p>[概 要] ＳＱＬ実行結果を取得します。</p>
     * <p>[詳 細] 通信異常情報を取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs ＳＱＬ実行結果
     * @return 検索結果
     * @throws SQLException ＢＤアクセスエラー発生時
     */
    protected List getResult(ResultSet newRs) throws SQLException {

        List list = new ArrayList();
        TushinInfoBO commAlarmInfo = new TushinInfoBO();

        while (newRs.next()) {
            commAlarmInfo.setKeihouCd(new KeihouCd(newRs.getShort("A_TUSHIN_CD")));
            commAlarmInfo.setKeihouNm(new KeihouNm(newRs.getString("A_TUSHIN_NM")));
            commAlarmInfo.setKeihouSbtCd(new KeihouSbtCd(newRs.getShort("A_KEIHOUSBT_CD")));
            commAlarmInfo.setKeihouSbtNm(new KeihouSbtNm(newRs.getString("A_KEIHOUSBT_NM")));
            commAlarmInfo.setKeihoSibtCd(new KeihoSibtCd(newRs.getByte("A_KEIHO_SIBT_CD")));
            commAlarmInfo.setKeihoSistCd(new KeihoSistCd(newRs.getByte("A_KEIHO_SIST_CD")));
            commAlarmInfo.setTidenMskFlg(new TidenMskFlg(newRs.getByte("A_TIDENMSK_FLG")));
            commAlarmInfo.setKeihoMskFlg(new KeihoMskFlg(newRs.getByte("A_KEIHO_MSK_FLG")));

            list.add(commAlarmInfo);
        }

        return list;
    }

}

/*
 * $Log: TushinSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */