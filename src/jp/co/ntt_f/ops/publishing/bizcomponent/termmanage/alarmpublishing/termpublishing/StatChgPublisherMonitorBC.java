package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.SQLException;
import java.util.ArrayList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.message.cs.common.StatChgBO;

/**
 * <p>[概 要] 監視端末状態変化電文配信処理コンポーネントクラスです。</p>
 * <p>[詳 細] 配信の必要有無を確認し、警報を配信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/12/18 v2_2-20 修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/12/18 山田 直樹 v2_2-20変更
 * @see AbstractStatChgPublishingBC
 */
public final class StatChgPublisherMonitorBC extends AbstractStatChgPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StatChgPublisherMonitorBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(StatChgPublisherMonitorBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視端末状態変化電文配信処理";

    /**
     * サービスセンタエンティティのエンティティ名称です。
     */
    private static final String E_SC = "E_SC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public StatChgPublisherMonitorBC(BusinessComponentContext componentContext) {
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

        // 個別監視の監視端末の場合
        if (param.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {

            // 監視端末用個別区域設定の監視設定をチェック
            int count = 0;
            SelectKtermKoAreaDAO selKtermKoArea = new SelectKtermKoAreaDAO(FUNCTION_NAME, null);

            try {
                count = ((Integer)(((ArrayList)selKtermKoArea.select(conn, param)).get(0))).intValue();

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);

            }

            if (count == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][監視端末用個別区域チェック] "
                            + param.getTermId() + "  "
                            + "param = " + param.toString());
                }
                return false;
            }

        // 基本監視の監視端末の場合
        } else {
            // 業拡用監視フラグをチェック
            if (checkSc(param)) {
                return false;
            }

            return true;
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

        // 業拡用監視フラグをチェック
        if (detail.getGykFlg() == GykFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][業拡フラグチェック] "
                        + param.getTermId() + "  "
                        + "detail = " + detail.toString());
            }
            return false;
        }

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            // 新設中設備監視設定の監視設定をチェック
            int count = 0;
            SelectSinsetuKansiDAO selSinsetuKnasi = new SelectSinsetuKansiDAO(FUNCTION_NAME, null);

            try {
                count = ((Integer)(((ArrayList)selSinsetuKnasi.select(conn, param)).get(0))).intValue();

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            //v2_2-20 変更行
            //if (count == 0) {
            if (count > 0) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][新設中設備監視設定チェック] "
                            + param.getTermId() + "  "
                            + "param = " + param.toString());
                }
                return false;
            }
        }

        return true;
    }

    /**
     * <p>[概 要] サービスセンタが業拡サービスセンタであるかどうかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 業拡サービスセンタである場合はtrue、そうでない場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkSc(PublisherParameterBO param)
            throws BusinessComponentException {

        // 業拡用監視フラグを取得
        ArrayList resultAl;
        SelectGykknsFlgDAO selGykknsFlg = new SelectGykknsFlgDAO(FUNCTION_NAME, null);

        try {
            resultAl = (ArrayList)selGykknsFlg.select(conn, param);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (resultAl.size() > 0) {
            int gykknsFlg = ((Integer)resultAl.get(0)).intValue();

            // 業拡サービスセンタである場合
            if (gykknsFlg == GykknsFlgConstants.FLAG_ON) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][業拡用監視フラグチェック] "
                            + param.getTermId() + "  "
                            + "param = " + param.toString());
                }
                return true;
            }

        } else {
            writeErrorLog("LZ00108", new String[]{E_SC, "scCd=" + param.getScCd()}, null);
            throw new BusinessComponentException(null);
        }

        return false;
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
 * $Log: StatChgPublisherMonitorBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
