package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.SQLException;
import java.util.ArrayList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;

/**
 * <p>[概 要] 基本統制端末配信処理コンポーネントクラスです。</p>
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
public final class AlarmPublisherCtrlBaseBC extends AbstractTermPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmPublisherCtrlBaseBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmPublisherCtrlBaseBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "基本統制端末端末配信処理";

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
    public AlarmPublisherCtrlBaseBC(BusinessComponentContext componentContext) {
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

        // 業拡用監視フラグチェック
        if (checkSc(param)) {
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

        // 業拡用監視フラグの場合
        if (detail.getGykFlg() == GykFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][業拡フラグチェック] "
                        + param.getTermId() + "  "
                        + "gykFlg = " + detail.getGykFlg());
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

            // 監視対象で無い新設中設備の場合
            //v2_2-20変更行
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

        // 警報確認フラグ ※初期値は「発生」
        int kakuninFlg = KeihoKakuninFlgConstants.FLAG_OFF;

        // 監視警報種別、監視端子種別の監視設定をチェック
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
        param.setTikitansisbtCd(detail.getTikitansisbtCd());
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
 * $Log: AlarmPublisherCtrlBaseBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
