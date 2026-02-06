package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] お客様端末の停電警報配信処理コンポーネントクラスです。</p>
 * <p>[詳 細] 配信の必要有無を確認し、警報を配信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/1/25 v2_2-18 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/25  山田 直樹 初版
 * @see AbstractPowerfailPublishingBC
 */
public final class PowerfailPublisherCustomerBC extends AbstractPowerfailPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailPublisherCustomerBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailPublisherCustomerBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末停電警報配信処理";


    /**
     * 警報確認フラグの値を格納します。
     */
    private int keihoKakuninFlg = KeihoKakuninFlgConstants.FLAG_OFF;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public PowerfailPublisherCustomerBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException {

        // 確認オプションの有無を取得
        TerminalBO termInfo = (TerminalBO)context.get(TerminalBO.TERM_INFO);

        // 警報確認フラグを設定
        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
        if (publishManager.isConfirmTerm(termInfo.getTermId())) {
            keihoKakuninFlg =  KeihoKakuninFlgConstants.FLAG_ON;

        } else {
            keihoKakuninFlg =  KeihoKakuninFlgConstants.FLAG_OFF;
        }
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

        // お客様用個別区域の監視設定をチェック
        int count = 0;
        SelectOkKoAreaDAO selOkKoArea = new SelectOkKoAreaDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selOkKoArea.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][お客様用個別区域チェック] "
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

        // 監視警報種別、監視端子種別の監視設定をチェック
        if (!checkKeihoSbt(param)) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][監視警報種別、監視端子種別設定チェック] "
                        + param.getTermId() + "  "
                        + "param = " + param.toString());
            }
            return false;
        }

        // お客様用監視設備資産管理会社の監視設定をチェック
        int count = 0;
        SelectOkKanSetSisnDAO selOkKanSetSisn = new SelectOkKanSetSisnDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)((ArrayList)selOkKanSetSisn.select(conn, param)).get(0)).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][お客様監視設備資産管理会社チェック] "
                        + param.getTermId() + "  "
                        + "param = " + param.toString());
            }

            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] 警報確認フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @return 警報確認フラグ
     */
    protected int getKeihoKakuninFlg(PublisherParameterBO param) {

        return keihoKakuninFlg;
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

        param.setSSisnkaiCd(detail.getSisnkaiSoCd());
        param.setKeihousbtCd(KeihouSbtCdConstants.POWER_FAILURE);

        if (MHH.isDebug()) {
            MHH.debug("-----詳細ビル停電検索パラメータ-----");
            MHH.debug("監視設備資産管理会社CD【" + param.getSSisnkaiCd() + "】");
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
 * $Log: PowerfailPublisherCustomerBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.1  2007/02/23 02:27:42  n-yamada
 * UT Complete
 *
 */
