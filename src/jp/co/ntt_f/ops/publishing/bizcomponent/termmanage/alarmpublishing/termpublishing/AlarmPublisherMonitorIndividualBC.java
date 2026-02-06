package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;

/**
 * <p>[概 要] 個別監視端末配信処理コンポーネントクラスです。</p>
 * <p>[詳 細] 配信の必要有無を確認し、警報を配信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/12/18 v2_2-20 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/12/18 山田 直樹 v2_2-20変更
 * @see AbstractTermPublishingBC
 */
public final class AlarmPublisherMonitorIndividualBC extends AbstractTermPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmPublisherMonitorIndividualBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmPublisherMonitorIndividualBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "個別監視端末配信処理";

    /**
     * 監視警報区分エンティティのエンティティ名称です。
     */
    private static final String E_KNS_KEI_KBN = "E_KNS_KEI_KBN";

    /**
     * 監視区域エンティティのエンティティ名称です。
     */
    private static final String E_KANSI_AREA = "E_KANSI_AREA";

    /**
     * 端末管理エンティティのエンティティ名称です。
     */
    private static final String E_TERM = "E_TERM";

    /**
     * 配信対象区分更新処理有無フラグです。
     */
    private boolean updateMikakuFlg = true;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AlarmPublisherMonitorIndividualBC(BusinessComponentContext componentContext) {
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

        // 監視端末用区個別域設定の監視設定をチェック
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
    protected boolean checkDetail(PublisherParameterBO param, AlarmDetailBO detail)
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

                // 配信対象区分更新処理
                try {
                    updateMikakuFlg(param.getKeihoId());

                } catch (BusinessComponentException bcEx) {
                    throw bcEx;
                }

                return false;
            }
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

        List resultAl = null;

        // 警報確認フラグ ※初期値は「発生」
        int kakuninFlg = KeihoKakuninFlgConstants.FLAG_OFF;

        // 監視端末の場合
        if (param.getKtermSbt() == KTermSbtConstants.MONITORING) {
            // 監視警報区分の監視設定をチェック
            SelectKnsKeiKbnDAO selKnsKeiKbn = new SelectKnsKeiKbnDAO(FUNCTION_NAME, null);

            try {
                resultAl = (List)selKnsKeiKbn.select(conn, param);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            if (resultAl.size() > 0) {
                kakuninFlg = ((Integer)resultAl.get(0)).intValue();

            } else {
                String serchKey =
                    "kansiPCd=" + PublishingConstants.NEWEST_KANSIP_CD
                    + " termId=" + param.getTermId()
                    + " keihoKbn=" + param.getKeihouKbn();
                writeErrorLog(NOT_FOUND_DATA, new String[]{E_KNS_KEI_KBN, serchKey}, null);
            }

        // 予備端末の場合
        } else if (param.getKtermSbt() == KTermSbtConstants.SPARE) {
            // 監視警報区分の監視設定をチェック
            SelectKnsKeiKbnSpareDAO selKnsKeiSpareKbn = new SelectKnsKeiKbnSpareDAO(FUNCTION_NAME, null);

            try {
                resultAl = (List)selKnsKeiSpareKbn.select(conn, param);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            if (resultAl.size() > 0) {
                int len = resultAl.size();
                for (int i = 0; i < len; i++) {
                    // 警報確認フラグの値が「確認」の場合
                    if (((Integer)resultAl.get(i)).intValue() == KeihoKakuninFlgConstants.FLAG_ON) {
                        kakuninFlg = KeihoKakuninFlgConstants.FLAG_ON;
                    }
                }

            } else {
                String tableName = E_KNS_KEI_KBN + " "
                        + E_KANSI_AREA + " "
                        + E_TERM;
                String serchKey =
                    "scCd=" + param.getScCd()
                    + " kansiPCd=" + PublishingConstants.NEWEST_KANSIP_CD
                    + " keihoKbn=" + param.getKeihouKbn()
                    + " termId=" + param.getTermId();
                writeErrorLog(NOT_FOUND_DATA, new String[]{tableName, serchKey}, null);
            }

        // ピンポイント端末の場合
        } else if (param.getKtermSbt() == KTermSbtConstants.PINPOINT) {

            kakuninFlg = KeihoKakuninFlgConstants.FLAG_ON;
        }

        return kakuninFlg;
    }

    /**
     * <p>[概 要] 警報情報を配信サーバ用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 警報情報
     * @return 配信サーバ用検索パラメータ
     */
    protected PublisherParameterBO setParamDetailInfo(PublisherParameterBO param, AlarmDetailBO detail) {

        if (detail.getHeHuFlg() == HeHuFlgConstants.GENERATING) {
            param.setKeihoId(detail.getGenId());
        } else if (detail.getHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            param.setKeihoId(detail.getRecvId());
        }

        param.setSotiId(detail.getSotiId());
        param.setKeihoSibtCd(detail.getKeihoSibtCd());
        param.setKeihoSistCd(detail.getKeihoSistCd());
        param.setKeihousbtCd(detail.getKeihousbtCd());
        param.setKeihouCd(detail.getKeihouCd());
        param.setKeisokuGid(detail.getKeisokuGid());

        // 警報種別を警報区分へ変換
        param.setKeihouKbn(
                PublishingUtil.changeAlarmKind(detail.getKeihousbtCd()));

        return param;
    }

    /**
     * <p>[概 要] 配信対象区分更新処理有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 配信対象区分更新処理有無フラグ
     */
    protected boolean getUpdateMikakuFlg() {

        return updateMikakuFlg;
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
 * $Log: AlarmPublisherMonitorIndividualBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
