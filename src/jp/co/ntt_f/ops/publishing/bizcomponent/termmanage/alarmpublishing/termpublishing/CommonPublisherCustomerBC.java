package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenEngSbtConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.cs.common.CommonAlarmDetailBO;

/**
 * <p>[概 要] お客様端末の共有警報配信処理です。</p>
 * <p>[詳 細] 配信の必要有無を確認し、警報を配信します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/5/2 CWK2-0094SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/5/2 戸谷 孝太郎 CWK2-0094SI4 バグ修正
 * @see AbstractCommonPublishingBC
 */
public final class CommonPublisherCustomerBC extends AbstractCommonPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonPublisherCustomerBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CommonPublisherCustomerBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "お客様端末共有警報配信処理";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public CommonPublisherCustomerBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 共有警報電文を配信サーバ用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termInfo 端末情報
     * @param alarm 警報電文
     * @return 配信サーバ用検索パラメータ
     */
    protected PublisherParameterBO setParamAlarmInfo(TerminalBO termInfo, AlarmBO alarm) {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setTermId(termInfo.getTermId());
        param.setTermSbt(termInfo.getTermSbt());
        param.setBillId(alarm.getBillId());
        param.setScCd(alarm.getScCd());
        param.setEigyoCd(alarm.getEigyoCd());
        param.setSitenCd(alarm.getSitenCd());

        return param;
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
     * <p>[概 要] 警報単位情報を配信用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 警報情報
     * @return 配信サーバ用検索パラメータ
     */
    protected PublisherParameterBO setParamDetailInfo(PublisherParameterBO param, CommonAlarmDetailBO detail) {

        param.setSotiId(detail.getSotiId());
        param.setSSisnkaiCd(detail.getSSisnkaiCd());
        param.setKeihousbtCd(detail.getKeihousbtCd());
        param.setTikitansisbtCd(detail.getTikitansisbtCd());

        return param;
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
    protected boolean checkDetail(PublisherParameterBO param, CommonAlarmDetailBO detail)
            throws BusinessComponentException {

        // M系・簡易REフラグをチェック
        if (detail.getMbFlg() == MbFlgConstants.BKUPRE) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][M系・簡易REフラグチェック] "
                        + param.getTermId() + "  "
                        + "detail = " + detail.toString());
            }
            return false;
        }

        // 新設中設備フラグをチェック
        if (detail.getSinsetuFlg() == SinsetuFlgConstants.FLAG_ON) {
            if (MHH.isDebug()) {
                MHH.debug("[破棄][新設中設備フラグチェック] "
                        + param.getTermId() + "  "
                        + "detail = " + detail.toString());
            }
            return false;
        }

        // CWK2-0094SI4 修正開始
//        int count = 0;
//
//        // お客様用監視設備資産管理会社の監視設定をチェック
//        SelectOkKanSetSisnDAO selOkKanSetSisn = new SelectOkKanSetSisnDAO(FUNCTION_NAME, null);
//
//        try {
//            count = ((Integer)((ArrayList)selOkKanSetSisn.select(conn, param)).get(0)).intValue();
//
//        } catch (SQLException sqlEx) {
//            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//        }
//
//        if (count > 0) {
//            // 監視警報種別の監視設定をチェック
//            SelectKansiKeihoSbtDAO selKansiKeihoSbt = new SelectKansiKeihoSbtDAO();
//
//            try {
//                count = ((Integer)(((ArrayList)selKansiKeihoSbt.select(conn, param)).get(0))).intValue();
//
//            } catch (SQLException sqlEx) {
//                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//            }
//
//            if (count > 0) {
//                return true;
//            }
//
//            // 監視端子種別の監視設定をチェック
//            SelectKansiTikiSbtDAO selKidou = new SelectKansiTikiSbtDAO(FUNCTION_NAME, null);
//
//            try {
//                count = ((Integer)(((ArrayList)selKidou.select(conn, param)).get(0))).intValue();
//
//            } catch (SQLException sqlEx) {
//                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//            }
//
//            if (count > 0) {
//                return true;
//            }
//
//            if (MHH.isDebug()) {
//                MHH.debug("[破棄][監視警報種別、監視端子種別設定チェック] "
//                        + param.getTermId() + "  "
//                        + "param = " + param.toString());
//            }
//
//        } else {
//            // 警報種別CDが「通信異常」の場合
//            if (detail.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
//                // 共有装置有無をチェック
//                if (checkSoti(param, detail)) {
//                    return true;
//                }
//                if (MHH.isDebug()) {
//                    MHH.debug("[破棄][共有有無チェック] "
//                            + param.getTermId() + "  "
//                            + "param = " + param.toString());
//                }
//
//            } else {
//                // 警報種別CDが「停電」の場合
//                if (param.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
//                    // 停電の他社資産設定の監視設定をチェック
//                    if (checkTasSisTiden(param)) {
//                        return true;
//                    }
//                }
//
//                // 地気端子種別CDが「エンジン運転」、「エンジン故障」の場合
//                if (param.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
//                        || param.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
//                    // エンジンの他社資産設定の監視設定をチェック
//                    if (checkTasSisEng(param)) {
//                        return true;
//                    }
//                }
//                if (MHH.isDebug()) {
//                    MHH.debug("[破棄][他社資産監視設定チェック] "
//                            + param.getTermId() + "  "
//                            + "param = " + param.toString());
//                }
//            }
//        }
//
//        return false;

        int count = 0;

        // 監視警報種別の監視設定をチェック
        SelectKansiKeihoSbtDAO selKansiKeihoSbt = new SelectKansiKeihoSbtDAO();

        try {
            count = ((Integer)(((ArrayList)selKansiKeihoSbt.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            // 監視端子種別の監視設定をチェック
            SelectKansiTikiSbtDAO selKidou = new SelectKansiTikiSbtDAO(FUNCTION_NAME, null);

            try {
                count = ((Integer)(((ArrayList)selKidou.select(conn, param)).get(0))).intValue();

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            if (count == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("[破棄][監視警報種別、監視端子種別設定チェック] "
                            + param.getTermId() + "  "
                            + "param = " + param.toString());
                }
                return false;
            }
        }

        // お客様用監視設備資産管理会社の監視設定をチェック
        SelectOkKanSetSisnDAO selOkKanSetSisn = new SelectOkKanSetSisnDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)((ArrayList)selOkKanSetSisn.select(conn, param)).get(0)).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count > 0) {
            return true;

        } else {
            // 警報種別CDが「通信異常」の場合
            if (detail.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
                // 共有装置有無をチェック
                if (checkSoti(param, detail)) {
                    return true;
                }

            } else {
                // 警報種別CDが「停電」の場合
                if (param.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                    // 停電の他社資産設定の監視設定をチェック
                    if (checkTasSisTiden(param)) {
                        return true;
                    }
                }

                // 地気端子種別CDが「エンジン運転」、「エンジン故障」の場合
                if (param.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION
                        || param.getTikitansisbtCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
                    // エンジンの他社資産設定の監視設定をチェック
                    if (checkTasSisEng(param)) {
                        return true;
                    }
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("[破棄][共有有無チェック] "
                        + param.getTermId() + "  "
                        + "param = " + param.toString());
            }
            return false;
        }
        // CWK2-0094SI4 修正終了
    }

    /**
     * <p>[概 要] 共有装置有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 共有警報情報
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkSoti(PublisherParameterBO param, CommonAlarmDetailBO detail)
         throws BusinessComponentException {

        ISelectDataAccessObject selCommTrblSoti = null;

        // 警報識別詳細CDが「基板異常」、もしくは「MURE/IMRE通信異常」の場合
        if (detail.getKeihoSistCd() == KeihoSistCdConstants.BASE_ERROR
                || detail.getKeihoSistCd() == KeihoSistCdConstants.MURE_COMM_ERROR) {
            selCommTrblSoti = new SelectChildCommTrblSotiMurePrimeDAO(FUNCTION_NAME, null);

        // 警報識別詳細CDが「RE通信異常」、もしくは「業務規制」の場合
        } else if (detail.getKeihoSistCd() == KeihoSistCdConstants.RE_COMM_ERROR
                    || detail.getKeihoSistCd() == KeihoSistCdConstants.BIZ_RGLT) {
            selCommTrblSoti = new SelectChildCommTrblSotiRePrimeDAO(FUNCTION_NAME, null);

        // 警報識別詳細CDが「S/L-U通信異常」、「M/L-U通信異常」、もしくは「FU通信異常」の場合
        } else {
            selCommTrblSoti = new SelectChildCommTrblSotiSluPrimeDAO(FUNCTION_NAME, null);
        }

        ArrayList resultAl;
        try {
            resultAl = (ArrayList)selCommTrblSoti.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (((Integer)resultAl.get(0)).intValue() > 0) {
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 停電の他社資産設定の監視設定をチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkTasSisTiden(PublisherParameterBO param)
         throws BusinessComponentException {

        param.setTidenEngSbt(TidenEngSbtConstants.POWER_FAILURE);

        int count = 0;
        SelectTasSisDAO selTasSis = new SelectTasSisDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selTasSis.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }

        return true;
    }

    /**
     * <p>[概 要] エンジンの他社資産設定の監視設定をチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkTasSisEng(PublisherParameterBO param)
        throws BusinessComponentException {

        int count = 0;

        // 他社資産設定をチェック
        param.setTidenEngSbt(TidenEngSbtConstants.ENGINE);
        SelectTasSisDAO selTasSis = new SelectTasSisDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selTasSis.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count == 0) {
            return false;
        }


        // 他社資産エンジン設定解除をチェック
        SelectTasSisEngKaiDAO selTasSisEngKai = new SelectTasSisEngKaiDAO(FUNCTION_NAME, null);

        try {
            count = ((Integer)(((ArrayList)selTasSisEngKai.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count > 0) {
            return false;
        }

        return true;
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
 * $Log: CommonPublisherCustomerBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
