package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
/**
 * <p>[概 要] 個別災対・情報表示・お客様監視端末の停電警報配信コンポーネントクラスです。</p>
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
public final class PowerfailPublisherCountryIndividualBC extends AbstractPowerfailPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailPublisherCountryIndividualBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailPublisherCountryIndividualBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "個別災対・情報表示・お客様端末停電警報配信処理";

    /**
     * 対象設定用確認区域の監視設定です。 ※false：設定無し、true：設定有り
     */
    private boolean tsKoAreaFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public PowerfailPublisherCountryIndividualBC(BusinessComponentContext componentContext) {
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

        int count = 0;

        // 対象設定用個別区域の監視設定をチェック
        SelectTsKoAreaDAO selTsKoArea = new SelectTsKoAreaDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selTsKoArea.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][対象設定用個別区域チェック] "
                        + param.getTermId() + "  "
                        + "param = " + param.toString());
            }
            return false;
        }


        // 対象設定用確認区域の監視設定をチェック
        SelectTsKakuAreaDAO selTsKakuArea = new SelectTsKakuAreaDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selTsKakuArea.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            writeFatalErrorLog(sqlEx);
            tsKoAreaFlg = false;
        }

        if (count > 0) {
            tsKoAreaFlg = true;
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

        try {

            int count = 0;

            // 対象設定用監視設備資産管理会社の監視設定をチェック
            SelectTsKanSetSisnDAO selTsKanSetSisn = new SelectTsKanSetSisnDAO(FUNCTION_NAME, null);
            count = ((Integer)((ArrayList)selTsKanSetSisn.select(conn, param)).get(0)).intValue();

            if (count == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][対象設定用監視設備資産管理会社チェック] "
                            + param.getTermId() + "  "
                            + "param = " + param.toString());
                }

                return false;
            }

            return true;

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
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

        // 警報確認フラグ ※初期値は「警報確認無し」
        int kakuninFlg = KeihoKakuninFlgConstants.FLAG_OFF;

        if (MHH.isDebug()) {
            MHH.debug("対象設定用確認設定【" + tsKoAreaFlg + "】");
        }

        // 対象設定用確認設定に監視設定がされている場合
        if (tsKoAreaFlg) {
            // 対象設定用確認設備資産管理会社の監視設定をチェック
            int count = 0;
            SelectTsKakuSetSisnDAO selTsKakuSetSisn = new SelectTsKakuSetSisnDAO(FUNCTION_NAME, null);

            try {
                count = ((Integer)((ArrayList)selTsKakuSetSisn.select(conn, param)).get(0)).intValue();

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            if (count > 0) {
                // 監視警報種別、監視端子種別の監視設定をチェック
                if (checkKeihoSbt(param)) {
                    kakuninFlg = KeihoKakuninFlgConstants.FLAG_ON;
                }
            }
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
 * $Log: PowerfailPublisherCountryIndividualBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.1  2007/02/23 02:27:42  n-yamada
 * UT Complete
 *
 */
