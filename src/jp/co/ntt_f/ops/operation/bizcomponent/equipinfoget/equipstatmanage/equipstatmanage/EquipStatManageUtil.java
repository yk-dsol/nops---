package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 設備状態管理機能ユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class EquipStatManageUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatManageUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private EquipStatManageUtil() {
    }

    /**
     * <p>[概 要] 電文に機能ID及び機能名等の情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 電文オブジェクト
     * @param bo ビジネスオブジェクト
     */
    public static void setInformation(AbstractCsMessage message, IBusinessComponent bo) {
        message.setSenderFunctionId(EquipStatManageConstants.FUNCTION_ID);
        message.setSenderFunctionName(bo.getFunctionName());
    }
}

/*
 * $Log: EquipStatManageUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
