package org.koitharu.kotatsu.details.ui.scrobbling

import androidx.core.view.isVisible
import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegateViewBinding
import org.koitharu.kotatsu.R
import org.koitharu.kotatsu.core.nav.AppRouter
import org.koitharu.kotatsu.databinding.ItemScrobblingInfoBinding
import org.koitharu.kotatsu.list.ui.model.ListModel
import org.koitharu.kotatsu.scrobbling.common.domain.model.ScrobblingInfo

fun scrobblingInfoAD(
	router: AppRouter,
) = adapterDelegateViewBinding<ScrobblingInfo, ListModel, ItemScrobblingInfoBinding>(
	{ layoutInflater, parent -> ItemScrobblingInfoBinding.inflate(layoutInflater, parent, false) },
) {
	binding.root.setOnClickListener {
		router.showScrobblingInfoSheet(bindingAdapterPosition)
	}

	bind {
		binding.imageViewCover.setImageAsync(item.coverUrl)
		binding.textViewService.setText(item.scrobbler.titleResId)
		binding.imageViewIcon.setImageResource(item.scrobbler.iconResId)
		binding.textViewTitle.text = item.title.ifBlank { context.getString(item.scrobbler.titleResId) }

		val statusStr = item.status?.let {
			context.resources.getStringArray(R.array.scrobbling_statuses).getOrNull(it.ordinal)
		}
		binding.textViewStatus.text = statusStr
		binding.textViewStatus.isVisible = !statusStr.isNullOrBlank()

		if (item.chapter > 0) {
			binding.textViewChapter.text = context.getString(R.string.chapter_number_short, item.chapter.toString())
			binding.textViewChapter.isVisible = true
		} else {
			binding.textViewChapter.isVisible = false
		}
		binding.layoutBadges.isVisible = binding.textViewStatus.isVisible || binding.textViewChapter.isVisible

		if (item.rating > 0f) {
			binding.ratingBar.rating = item.rating * binding.ratingBar.numStars
			binding.ratingBar.isVisible = true
		} else {
			binding.ratingBar.isVisible = false
		}

		if (item.externalUrl.isNotBlank()) {
			binding.buttonOpenBrowser.isVisible = true
			binding.buttonOpenBrowser.setOnClickListener {
				router.openExternalBrowser(item.externalUrl)
			}
		} else {
			binding.buttonOpenBrowser.isVisible = false
		}
	}
}
