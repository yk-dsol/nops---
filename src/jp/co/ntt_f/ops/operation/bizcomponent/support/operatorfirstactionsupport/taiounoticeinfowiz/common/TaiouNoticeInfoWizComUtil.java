package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.taiounoticeinfowiz.common;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.common.constants.TaioBunruiNoticeInfoCondFlgConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common.OpeFstActSptComKeihouNaiyoListBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaiouNoticeInfoWizReqBO;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaioubunruiSysalmSetJoEnBO;

/**
 * <p>[概 要] 対応分類・アラーム作成ウィザード用ユーティリティクラスです。</p>
 * <p>[詳 細] 業務処理を実施します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author
 */

public final class TaiouNoticeInfoWizComUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TaiouNoticeInfoWizComUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TaiouNoticeInfoWizComUtil() {
    }

    /**
     * <p>[概 要] ウィザード条件設定未設定値設定処理起動。</p>
     * <p>[詳 細] ウィザード条件設定の項目に未設定値（ALL9）を設定する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 対応分類・アラーム作成ウィザード要求BOパラメータ
     */
    public static void setNodataWizCond(TaiouNoticeInfoWizReqBO reqMessage) {

        TaioubunruiSysalmSetJoEnBO enData = null;
        // 警報リスト
        List keihoList = new ArrayList();

        // 入力情報取得
        enData = reqMessage.getKeyData();

        switch (enData.getJokenKbn()) {
        case TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_COMMON:
            // 0:共通の場合
            // ビルID、監視装置ID、対応分類CDにALL9設定
            enData.setBillIdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW);
            enData.setSotiIdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW);
            enData.setTaioubunruiCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW);
            break;
        case TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_BILL:
            // 1:ビル別の場合
            // ビル資産管理会社CD、監視装置ID、対応分類CDにALL9設定
            enData.setSisnkaiBillCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW);
            enData.setSotiIdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW);
            enData.setTaioubunruiCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW);
            break;
        case TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SOTI:
            // 2:装置別の場合
            // ビル資産管理会社CD、設備資産管理会社CD、装置群CD、装置種別群CD、対応分類CDにALL9設定
            enData.setSisnkaiBillCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW);
            enData.setSisnkaiSotCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW);
            enData.setSotignCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT);
            enData.setSotisbtCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT);
            enData.setTaioubunruiCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_TAIOUBUNRUI_CDW);
            break;
        case TaioBunruiNoticeInfoCondFlgConstants.JOKEN_KBN_SUPPORT:
            // 3:対応分類の場合
            // ビル資産管理会社CD、設備資産管理会社CD、装置群CD、装置種別群CD、ビルID、監視装置IDにALL9設定
            enData.setSisnkaiBillCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_BILL_CDW);
            enData.setSisnkaiSotCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SISNKAI_SOT_CDW);
            enData.setSotignCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTIGN_CDW_INT);
            enData.setSotisbtCdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTISBT_CDW_INT);
            enData.setBillIdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_BILL_IDW);
            enData.setSotiIdw(TaioBunruiNoticeInfoCondFlgConstants.WIZ_SOTI_IDW);

            // 警報リストALL9設定１件
            OpeFstActSptComKeihouNaiyoListBO keihouListBO = new OpeFstActSptComKeihouNaiyoListBO();
            // 警報リストALL9設定
            keihouListBO.setKeihousbtCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOUSBT_CDW);
            keihouListBO.setKeihouCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHOU_CDW);
            keihouListBO.setKeihouSibtCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIBT_CDW);
            keihouListBO.setKeihouSistCd(TaioBunruiNoticeInfoCondFlgConstants.WIZ_KEIHO_SIST_CDW);
            keihoList.add(keihouListBO);
            // 警報リストを設定
            reqMessage.setSetupKeihouList(keihoList);
            break;
        default:
            break;
        }

        // ウィザード条件設定を設定
        reqMessage.setKeyData(enData);
    }
}

/*
 * $Log: TaiouNoticeInfoWizComUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
