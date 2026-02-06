package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup;

import jp.co.ntt_f.ops.client.base.gui.widgets.IFilterMenuTarget;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;

/**
 * <p>[概 要] ポップアップ表示対象を表現するインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public interface ISupportSituationFilterMenuTarget extends IFilterMenuTarget {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: ISupportSituationFilterMenuTarget.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] 対応情報登録（BL・業拡[監視対象]）1/2の表示可能フラグを返します。</p>
     * <p>[詳 細] 対応情報登録（BL・業拡[監視対象]）1/2の表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleSeBlExbizMonitorTarget1CL();

    /**
     * <p>[概 要] 対応情報登録（BL・業拡[監視対象]）1/2の画面間パラメータを返します。</p>
     * <p>[詳 細] 対応情報登録（BL・業拡[監視対象]）1/2への画面間パラメータを作成してください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面間パラメータ
     * @see SupportEntryCP
     */
    SupportEntryCP getSupportEntryCP();

    /**
     * <p>[概 要] 対応情報検索条件設定の表示可能フラグを返します。</p>
     * <p>[詳 細] 対応情報検索条件設定画面の表示判定ロジックを組み込んでください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 表示 可／不可フラグ
     */
    boolean canVisibleSupportInfoSearchCondSetupCL();

    /**
     * <p>[概 要] 対応情報検索条件設定の画面間パラメータを返します。</p>
     * <p>[詳 細] 対応情報検索条件設定への画面間パラメータを作成してください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面間パラメータ
     * @see SupportInfoSearchCondSetupCP
     */
    SupportInfoSearchCondSetupCP getSupportInfoSearchCondSetupCP();
}

/*
 * $Log: ISupportSituationFilterMenuTarget.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */