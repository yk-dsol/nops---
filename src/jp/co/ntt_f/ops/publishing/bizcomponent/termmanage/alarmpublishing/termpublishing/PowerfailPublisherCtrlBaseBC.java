package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 基本統制端末停電警報配信処理コンポーネントクラスです。</p>
 * <p>[詳 細] 配信の必要有無を確認し、警報を配信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/1/25  v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/25  山田 直樹 初版
 * @see AbstractPowerfailPublishingBC
 */
public final class PowerfailPublisherCtrlBaseBC extends AbstractPowerfailPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailPublisherCtrlBaseBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailPublisherCtrlBaseBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "基本統制端末停電警報配信処理";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public PowerfailPublisherCtrlBaseBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 警報電文の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @return 配信有無
     */
    protected boolean checkAlarm(PublisherParameterBO param)
            throws BusinessComponentException {

        // サービスセンタをチェック
        if (checkSc(param)) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][サービスセンタチェック] "
                        + param.getTermId() + "  "
                        + "param = " + param.toString());
            }
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @param detail 警報情報
     * @return 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkDetail(PublisherParameterBO param, PowerfailDetailBO detail)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("業拡装置フラグ【" + detail.getGyksotiFlg() + "】");
        }

        // 業拡装置フラグの場合
        if (detail.getGyksotiFlg() == GykFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][業拡装置フラグチェック] "
                        + param.getTermId() + "  "
                        + "gykFlg = " + detail.getGyksotiFlg());
            }

            return false;
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信]  " + param.getTermId());
        }
        return true;
    }

    /**
     * <p>[概 要] 警報確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @return 警報確認フラグ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected int getKeihoKakuninFlg(PublisherParameterBO param)
        throws BusinessComponentException {

        // 警報確認フラグ ※初期値は「確認なし」
        int kakuninFlg = KeihoKakuninFlgConstants.FLAG_OFF;

        // 監視警報種別の監視設定をチェック
        if (checkKeihoSbt(param)) {
            kakuninFlg = KeihoKakuninFlgConstants.FLAG_ON;
        }

        return kakuninFlg;
    }

    /**
     * <p>[概 要] 警報単位情報を配信用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 警報情報
     * @return 配信サーバ用検索パラメータ
     */
    protected PublisherParameterBO setParamDetailInfo(PublisherParameterBO param, PowerfailDetailBO detail) {

        // 警報区分と警報種別CDに停電を設定
        param.setKeihouKbn(KeihouKbnConstants.POWER_FAILURE);
        param.setKeihousbtCd(KeihouSbtCdConstants.POWER_FAILURE);

        if (MHH.isDebug()) {
            MHH.debug("-----詳細ビル停電検索パラメータ-----");
            MHH.debug("警報区分【" + param.getKeihouKbn() + "】");
            MHH.debug("警報種別CD【" + param.getKeihousbtCd() + "】");
        }

        return param;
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
 * $Log: PowerfailPublisherCtrlBaseBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.1  2007/02/23 02:27:42  n-yamada
 * UT Complete
 *
 */
