package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.common;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報履歴取得処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 警報履歴取得を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0010 MA 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/28 原口 雅則 初版
 */
public final class KeihorGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihorGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：画面初期表示制御処理
     */
    private static final String FUNCTION_NAME = "警報履歴取得処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(KeihorGetBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public KeihorGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }

    /**
     * <p>[概 要] 画面初期表示制御処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 画面初期表示制御処理に失敗した場合
     * @throws EscapeBusinessComponentException 画面初期表示制御処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 初期情報取得要求電文取得
        KeihorGetBO request = (KeihorGetBO) context
                        .get(KeihorGetBO.REQUEST_PARAM_KEY);

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 警報履歴の取得
            List keihorList = getKeihor(conn, request);

            // 警報履歴は１件しか取得できないので先頭の１件目を取得
            KeihorGetBO bo = (KeihorGetBO) keihorList.get(0);

            // 監視装置名称を編集し設定する
            bo.setSotNm(createSotNm(bo));

            // 結果電文をコンポーネントコンテキストに格納
            context.put(KeihorGetBO.RESPONSE_PARAM_KEY, bo);

        } catch (SQLException e) {

            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] 警報履歴を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 警報履歴取得要求電文
     * @return 警報履歴
     * @throws SQLException 警報履歴の取得に失敗した場合
     */
    private List getKeihor(
            DBConnection conn,
            KeihorGetBO request)
    throws SQLException {

        KeihorGetDAO getDAO = new KeihorGetDAO(request.getUserId());

        return (List) getDAO.select(conn, request);
    }

    /**
     * <p>[概 要] 監視装置名称を生成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihorGetBo 警報履歴取得結果格納クラス
     * @return 監視装置名称
     */
    private String createSotNm(KeihorGetBO keihorGetBo) {

        StringBuffer sb = new StringBuffer();

        if (keihorGetBo.getSotNm1() == null) {
            sb.append(StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 30));
        } else {
            sb.append(StringUtil.rtrim(keihorGetBo.getSotNm1()));
        }

        sb.append(PaddingCharConstants.PADDING_CHAR);

        if (keihorGetBo.getSotNm1() == null) {
            sb.append(StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 30));
        } else {
            if (keihorGetBo.getSotNm2() == null) {
                sb.append(PaddingCharConstants.DOUBLE_HYPHEN);
            } else {
                sb.append(StringUtil.rtrim(keihorGetBo.getSotNm2()));
            }
        }
        sb.append(PaddingCharConstants.PADDING_CHAR);

        String goki;

        if (keihorGetBo.getGoki() == NullValueConstants.INT_NULL) {
            goki = StringUtil.rightPadding("", PaddingCharConstants.SINGLE_QUEST, 4);
        } else {
            goki = String.valueOf(keihorGetBo.getGoki());
        }

        return sb.toString() + goki;
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}

/*
 * $Log: KeihorGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
