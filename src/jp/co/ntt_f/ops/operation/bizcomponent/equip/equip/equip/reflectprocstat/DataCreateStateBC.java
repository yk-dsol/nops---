package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.reflectprocstat;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.startreq.DataCreateRequestCommon;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStateRequestBO;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStateResponseBO;
import jp.co.ntt_f.ops.operation.soap.equip.DataCreateStateResponseDetailBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ反映処理状態取得処理のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 智明
 */
public final class DataCreateStateBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataCreateStateBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
            MessageHandlerUtil.getMessageHandlingHelper(DataCreateStateBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ反映処理状態取得処理機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataCreateStateBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        DataCreateStateResponseBO res = (DataCreateStateResponseBO) context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        try {
            // BOの作成
            DataSakuseiBO dSak = new DataSakuseiBO();

            DataCreateStateRequestBO req = (DataCreateStateRequestBO)
                                    context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

            if (req != null) {
                dSak.setUserId(req.getUserId());
            }
            // 検索条件
            dSak.setDataCreateId(req.getDataCreateId());
            // 検索処理
            DataSakuseiSelectDAO dSakSelDao = new DataSakuseiSelectDAO(context, dSak.getUserId());

            ArrayList detaiList = (ArrayList) dSakSelDao.select(conn, dSak);

            if (MHH.isDebug()) {
                MHH.debug("検索結果 = " + detaiList.size() + " 件。");
            }
            Iterator it = detaiList.iterator();

            DataCreateStateResponseDetailBO[] drdBo = new DataCreateStateResponseDetailBO[detaiList.size()];

            int count = 0;

            while (it.hasNext()) {

                DataSakuseiBO row = (DataSakuseiBO)it.next();
                DataCreateStateResponseDetailBO dbo = new DataCreateStateResponseDetailBO();
                // データ作成識別ＣＤ
                dbo.setDataDistingCd(row.getDataDistingCd());
                // データ作成対象ＩＤ
                dbo.setDataTargetId(row.getDataTargetId());
                // データ反映処理状態
                dbo.setDataReflectState(row.getdataReflectState());
                // エラー内容
                dbo.setErrorContents(row.getErrorNaiyo());

                drdBo[count] = dbo;

                if (MHH.isDebug()) {
                    MHH.debug("データ作成識別ＣＤ: " + row.getDataDistingCd());
                    MHH.debug("データ作成対象ＩＤ: " + row.getDataTargetId());
                    MHH.debug("データ反映処理状態: " + row.getdataReflectState());
                    MHH.debug("エラー内容        : " + row.getErrorNaiyo());
                }
                res.setDetailBO(drdBo);
                count++;
            }

            res.setRepeatCount(String.valueOf(count));

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            // 異常の場合
            res.setReturnCd(DataCreateRequestCommon.STATUS_1);
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログ、サーバ実行ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
 * $Log: DataCreateStateBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

