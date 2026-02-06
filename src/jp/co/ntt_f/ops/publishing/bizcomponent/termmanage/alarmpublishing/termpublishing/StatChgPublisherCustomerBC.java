package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;

/**
 * <p>[概 要] お客様端末状態変化電文配信処理コンポーネントクラスです。</p>
 * <p>[詳 細] 配信の必要有無を確認し、警報を配信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractStatChgPublishingBC
 */
public final class StatChgPublisherCustomerBC extends AbstractStatChgPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StatChgPublisherCustomerBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(StatChgPublisherCustomerBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末状態変化電文配信処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public StatChgPublisherCustomerBC(BusinessComponentContext componentContext) {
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
     * <p>[概 要] 警報情報を配信サーバ用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 警報情報
     * @return 配信サーバ用検索パラメータ
     */
    protected PublisherParameterBO setParamDetailInfo(PublisherParameterBO param, StatChgBO detail) {

        param.setSotiId(detail.getSotiId());
        param.setKeihoSibtCd(detail.getKeihoSibtCd());
        param.setKeihoSistCd(detail.getKeihoSistCd());
        param.setKeihousbtCd(detail.getKeihousbtCd());
        param.setKeihouCd(detail.getKeihouCd());

        param.setSSisnkaiCd(detail.getSSisnkaiCd());
        param.setTikitansisbtCd(detail.getTikitansisbtCd());

        return param;
    }

    /**
     * <p>[概 要] 警報の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @param detail 警報情報
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkDetail(PublisherParameterBO param, StatChgBO detail)
            throws BusinessComponentException {

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][新設中設備フラグチェック] "
                        + param.getTermId() + "  "
                        + "detail = " + detail.toString());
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


        // 状態変化電文の場合
        if (param.getMessageKind() == MessageKindConstants.STATUS_CHG) {
            // 監視警報種別、監視端子種別の監視設定をチェック
            if (!checkKeihoSbt(param)) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][監視警報種別、監視端子種別設定チェック] "
                            + param.getTermId() + "  "
                            + "param = " + param.toString());
                }
                return false;
            }
        }

        return true;
    }

    /**
     * <p>[概 要] 監視警報種別、監視端子種別エンティティの監視設定を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkKeihoSbt(PublisherParameterBO param)
            throws BusinessComponentException {

        try {
            int count = 0;

            // 監視警報種別の監視設定をチェック
            SelectKansiKeihoSbtDAO selKansiKeihoSbt = new SelectKansiKeihoSbtDAO();
            count = ((Integer)(((ArrayList)selKansiKeihoSbt.select(conn, param)).get(0))).intValue();

            if (count == 0) {
                // 監視端子種別の監視設定をチェック
                SelectKansiTikiSbtDAO selKidou = new SelectKansiTikiSbtDAO(FUNCTION_NAME, null);
                count = ((Integer)(((ArrayList)selKidou.select(conn, param)).get(0))).intValue();

                if (count == 0) {
                    return false;
                }
            }

            return true;

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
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
 * $Log: StatChgPublisherCustomerBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
