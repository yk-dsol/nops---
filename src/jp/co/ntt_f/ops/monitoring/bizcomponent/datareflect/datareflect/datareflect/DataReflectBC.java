package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// CWK2-0015SP 追加行
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] データ反映機能ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/17 CWK2-0015SP 対応。
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 * @author 2006/03/17 鈴木 加奈 CWK2-0015SP 機能改善
 */
final class DataReflectBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataReflectBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataReflectBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マスタデータ更新処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataReflectBC(BusinessComponentContext context) {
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
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("▲" + FUNCTION_NAME + " 開始▲");
        }

        AbstractMonitoringBusinessComponent dateReflectCo = null;
        AbstractMonitoringBusinessComponent eMacroKeihjFlagUpdateBC = null;
        AbstractMonitoringBusinessComponent engineFlgUpdateBC = null;
        AbstractMonitoringBusinessComponent xferuaNoReplaceReBC = null;

        // CWK2-0015SP 削除行
        // AbstractMonitoringBusinessComponent eUntenTmDeleteBC = null;

        DataSakuseiBO dbo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        if (DataSasbtCdConstants.BILL_EN == dbo.getDataSasbtCd()) {
            // ビルのデータ反映処理です。
            dateReflectCo = new MonitorDataReflectBilBC(context);
            engineFlgUpdateBC = new EngineFlgUpdateBC(context);

            if (MHH.isDebug()) {
                MHH.debug("[[ビルのデータ反映処理実施]]");
            }

            dateReflectCo.action();
            if (MHH.isDebug()) {
                MHH.debug("[差分更新実施]");
            }

            engineFlgUpdateBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[エンジン有無更新実施]");
            }

        } else if (DataSasbtCdConstants.RE_EN == dbo.getDataSasbtCd()) {
            // REのデータ反映処理です。
            dateReflectCo = new MonitorDataReflectReBC(context);
            eMacroKeihjFlagUpdateBC = new EMacroKeihjFlagUpdateBC(context);
            engineFlgUpdateBC = new EngineFlgUpdateBC(context);
            xferuaNoReplaceReBC = new XferuaNoReplaceReBC(context);

            if (MHH.isDebug()) {
                MHH.debug("[[REのデータ反映処理実施]]");
            }

            dateReflectCo.action();
            if (MHH.isDebug()) {
                MHH.debug("[差分更新実施]");
            }

            eMacroKeihjFlagUpdateBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[マクロ警報対象フラグ更新実施]");
            }

            engineFlgUpdateBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[エンジン有無更新実施]");
            }

            xferuaNoReplaceReBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[REUA番号入れ替え処理実施]");
            }

        } else if (DataSasbtCdConstants.SNMP_EN == dbo.getDataSasbtCd()) {
            // SNMPのデータ反映処理です。
            dateReflectCo = new MonitorDataReflectSnmpBC(context);
            eMacroKeihjFlagUpdateBC = new EMacroKeihjFlagUpdateBC(context);
            engineFlgUpdateBC = new EngineFlgUpdateBC(context);

            if (MHH.isDebug()) {
                MHH.debug("[[SNMPのデータ反映処理実施]]");
            }

            dateReflectCo.action();
            if (MHH.isDebug()) {
                MHH.debug("[差分更新実施]");
            }

            eMacroKeihjFlagUpdateBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[マクロ警報対象フラグ更新実施]");
            }

            engineFlgUpdateBC.action();
            if (MHH.isDebug()) {
                MHH.debug("[エンジン有無更新実施]");
            }

        }

        // CWK2-0015SP 追加開始
        // ビルグループ管理（排他用テーブル）の作成を行います
        IBusinessComponent exclusBc = new ExclusBC(context);
        exclusBc.action();
        // CWK2-0015SP 追加終了

        if (MHH.isDebug()) {
            MHH.debug("▼" + FUNCTION_NAME + " 終了▼");
        }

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
 * $Log: DataReflectBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

